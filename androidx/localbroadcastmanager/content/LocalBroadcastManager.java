package androidx.localbroadcastmanager.content;

import X.C458310HrO;
import X.C458320HrP;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes3.dex */
public final class LocalBroadcastManager {
    public static LocalBroadcastManager mInstance;
    public static final Object mLock = new Object();
    public final Context mAppContext;
    public final Handler mHandler;
    public final HashMap<BroadcastReceiver, ArrayList<C458310HrO>> mReceivers = new HashMap<>();
    public final HashMap<String, ArrayList<C458310HrO>> mActions = new HashMap<>();
    public final ArrayList<C458320HrP> mPendingBroadcasts = new ArrayList<>();

    public void executePendingBroadcasts() {
        int size;
        C458320HrP[] c458320HrPArr;
        while (true) {
            synchronized (this.mReceivers) {
                size = this.mPendingBroadcasts.size();
                if (size > 0) {
                    c458320HrPArr = new C458320HrP[size];
                    this.mPendingBroadcasts.toArray(c458320HrPArr);
                    this.mPendingBroadcasts.clear();
                } else {
                    return;
                }
            }
            int i = 0;
            do {
                C458320HrP c458320HrP = c458320HrPArr[i];
                int size2 = c458320HrP.LIZIZ.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C458310HrO c458310HrO = c458320HrP.LIZIZ.get(i2);
                    if (!c458310HrO.LIZLLL) {
                        c458310HrO.LIZIZ.onReceive(this.mAppContext, c458320HrP.LIZ);
                    }
                }
                i++;
            } while (i < size);
        }
    }

    public void sendBroadcastSync(Intent intent) {
        if (sendBroadcast(intent)) {
            executePendingBroadcasts();
        }
    }

    public static LocalBroadcastManager getInstance(Context context) {
        LocalBroadcastManager localBroadcastManager;
        synchronized (mLock) {
            if (mInstance == null) {
                mInstance = new LocalBroadcastManager(context.getApplicationContext());
            }
            localBroadcastManager = mInstance;
        }
        return localBroadcastManager;
    }

    public LocalBroadcastManager(Context context) {
        this.mAppContext = context;
        final Looper mainLooper = context.getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(mainLooper) { // from class: X.0H1k
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message.what != 1) {
                        super.handleMessage(message);
                    } else {
                        this.r.executePendingBroadcasts();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LocalBroadcastManager_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.mReceivers) {
            ArrayList<C458310HrO> arrayListRemove = this.mReceivers.remove(broadcastReceiver);
            if (arrayListRemove == null) {
                return;
            }
            for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                C458310HrO c458310HrO = arrayListRemove.get(size);
                c458310HrO.LIZLLL = true;
                for (int i = 0; i < c458310HrO.LIZ.countActions(); i++) {
                    String action = c458310HrO.LIZ.getAction(i);
                    ArrayList<C458310HrO> arrayList = this.mActions.get(action);
                    if (arrayList != null) {
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            C458310HrO c458310HrO2 = arrayList.get(size2);
                            if (c458310HrO2.LIZIZ == broadcastReceiver) {
                                c458310HrO2.LIZLLL = true;
                                arrayList.remove(size2);
                            }
                        }
                        if (arrayList.size() <= 0) {
                            this.mActions.remove(action);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public boolean sendBroadcast(Intent intent) {
        String str;
        String str2;
        synchronized (this.mReceivers) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.mAppContext.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            int flags = intent.getFlags() & 8;
            ?? r5 = 1;
            ArrayList<C458310HrO> arrayList = this.mActions.get(intent.getAction());
            if (arrayList != null) {
                ArrayList arrayList2 = null;
                int i = 0;
                while (i < arrayList.size()) {
                    C458310HrO c458310HrO = arrayList.get(i);
                    if (!c458310HrO.LIZJ) {
                        str = action;
                        str2 = strResolveTypeIfNeeded;
                        if (c458310HrO.LIZ.match(str, str2, scheme, data, categories, "LocalBroadcastManager") >= 0) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c458310HrO);
                            c458310HrO.LIZJ = true;
                        }
                    } else {
                        str = action;
                        str2 = strResolveTypeIfNeeded;
                    }
                    i++;
                    r5 = 1;
                    action = str;
                    strResolveTypeIfNeeded = str2;
                }
                if (arrayList2 != null) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        ((C458310HrO) arrayList2.get(i2)).LIZJ = false;
                    }
                    this.mPendingBroadcasts.add(new C458320HrP(intent, arrayList2));
                    if (!QmiHandler.hasMessages2(this.mHandler, r5)) {
                        this.mHandler.sendEmptyMessage(r5);
                    }
                    return r5;
                }
            }
            return false;
        }
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.mReceivers) {
            C458310HrO c458310HrO = new C458310HrO(intentFilter, broadcastReceiver);
            ArrayList<C458310HrO> arrayList = this.mReceivers.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.mReceivers.put(broadcastReceiver, arrayList);
            }
            arrayList.add(c458310HrO);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                ArrayList<C458310HrO> arrayList2 = this.mActions.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.mActions.put(action, arrayList2);
                }
                arrayList2.add(c458310HrO);
            }
        }
    }
}
