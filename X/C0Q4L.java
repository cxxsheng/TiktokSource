package X;

import android.view.View;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Pair;

/* renamed from: X.0Q4L, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q4L {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(CallContext callContext) {
        View hybridView;
        if (C0Q4M.LIZ.getValue().booleanValue() && callContext != null && (hybridView = callContext.getHybridView()) != null) {
            hybridView.setTag(R.id.ozg, null);
        }
    }

    public static void LIZJ(CallContext callContext, Object obj, OnMessageListener onMessageListener) {
        View hybridView;
        HashSet linkedHashSet;
        if (C0Q4M.LIZ.getValue().booleanValue() && callContext != null && (hybridView = callContext.getHybridView()) != null) {
            Object tag = hybridView.getTag(R.id.ozg);
            if (!(tag instanceof LinkedHashSet) || (linkedHashSet = (HashSet) tag) == null) {
                linkedHashSet = new LinkedHashSet();
                hybridView.setTag(R.id.ozg, linkedHashSet);
            }
            linkedHashSet.add(new Pair(obj, onMessageListener));
        }
    }

    public static void LIZ(View view, WRDSManager wRDSManager, MessageHub messageHub) {
        HashSet hashSet;
        HashSet hashSet2;
        C0Q4M c0q4m = C0Q4M.LIZ;
        if (c0q4m.getValue().booleanValue()) {
            if (messageHub != null) {
                if (c0q4m.getValue().booleanValue()) {
                    Object tag = view.getTag(R.id.ozk);
                    if ((tag instanceof LinkedHashSet) && (hashSet2 = (HashSet) tag) != null) {
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            IPreviewSyncDataType iPreviewSyncDataType = (IPreviewSyncDataType) pair.getFirst();
                            OnWRDSDataUpdateListener onWRDSDataUpdateListener = (OnWRDSDataUpdateListener) pair.getSecond();
                            if (iPreviewSyncDataType != null && onWRDSDataUpdateListener != null) {
                                messageHub.removeWRDSListener(iPreviewSyncDataType, onWRDSDataUpdateListener);
                            }
                        }
                    }
                    view.setTag(R.id.ozk, null);
                    return;
                }
                return;
            }
            if (c0q4m.getValue().booleanValue()) {
                Object tag2 = view.getTag(R.id.ozj);
                if ((tag2 instanceof LinkedHashSet) && (hashSet = (HashSet) tag2) != null) {
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        OnRoomDataSyncListener onRoomDataSyncListener = (OnRoomDataSyncListener) it2.next();
                        if (onRoomDataSyncListener != null && wRDSManager != null) {
                            wRDSManager.removeDataSyncListener(onRoomDataSyncListener);
                        }
                    }
                }
                view.setTag(R.id.ozj, null);
            }
        }
    }

    public static void LIZLLL(View view, DataCenter dataCenter, MessageHub messageHub) {
        HashSet hashSet;
        IMessageManager iMessageManager;
        if (C0Q4M.LIZ.getValue().booleanValue()) {
            Object tag = view.getTag(R.id.ozg);
            if (tag instanceof LinkedHashSet) {
                hashSet = (HashSet) tag;
            } else {
                hashSet = null;
            }
            if (messageHub != null) {
                if (hashSet != null) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        Object first = pair.getFirst();
                        OnMessageListener onMessageListener = (OnMessageListener) pair.getSecond();
                        if (onMessageListener != null) {
                            if (first instanceof String) {
                                messageHub.removeMessageListener((String) first, onMessageListener);
                            } else if (first instanceof Integer) {
                                messageHub.removeMessageListener(((Number) first).intValue(), onMessageListener);
                            }
                        }
                    }
                }
            } else if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null && hashSet != null) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    OnMessageListener onMessageListener2 = (OnMessageListener) ((Pair) it2.next()).getSecond();
                    if (onMessageListener2 != null) {
                        iMessageManager.removeMessageListener(onMessageListener2);
                    }
                }
            }
            view.setTag(R.id.ozg, null);
        }
    }
}
