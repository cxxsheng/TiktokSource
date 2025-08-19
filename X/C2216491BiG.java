package X;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.dispatcher.raw.IRawDataObservable;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.util.ReaderLog;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1BiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216491BiG implements IRawDataObservable, IClient {
    public final HashMap<String, Set<IReceiver>> a = new HashMap<>();
    public final HashMap<IReceiver, String> b = new HashMap<>();
    public ReaderClient c;

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final synchronized void onDestroy() {
        this.a.clear();
        this.b.clear();
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        this.c = readerClient;
    }

    @Override // com.dragon.reader.lib.dispatcher.raw.IRawDataObservable
    public final synchronized void unregister(IReceiver iReceiver) {
        if (iReceiver == null) {
            return;
        }
        String strRemove = this.b.remove(iReceiver);
        if (TextUtils.isEmpty(strRemove)) {
            return;
        }
        Set<IReceiver> set = this.a.get(strRemove);
        if (set != null) {
            set.remove(iReceiver);
        }
    }

    @Override // com.dragon.reader.lib.dispatcher.raw.IRawDataObservable
    public final void dispatch(Object obj) {
        String name = obj.getClass().getName();
        synchronized (this) {
            Set<IReceiver> set = this.a.get(name);
            if (set != null && !set.isEmpty()) {
                int size = set.size();
                IReceiver[] iReceiverArr = new IReceiver[size];
                Iterator<IReceiver> it = set.iterator();
                for (int i = 0; i < size; i++) {
                    if (it.hasNext()) {
                        iReceiverArr[i] = it.next();
                    }
                }
                for (int i2 = 0; i2 < size; i2++) {
                    try {
                        iReceiverArr[i2].onReceive(obj);
                    } catch (Exception e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dispatch error:");
                        sb.append(Log.getStackTraceString(e));
                        ReaderLog.e(StringBuilderCache.release(sb), new Object[0]);
                        if (this.c != null) {
                            this.c.j.LIZ(e);
                        } else {
                            throw e;
                        }
                    }
                }
            }
        }
    }

    @Override // com.dragon.reader.lib.dispatcher.raw.IRawDataObservable
    public final <T> void register(IReceiver<T> iReceiver) {
        Type[] genericInterfaces = iReceiver.getClass().getGenericInterfaces();
        if (genericInterfaces != null && genericInterfaces.length != 0) {
            Type type = genericInterfaces[0];
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 == Object.class) {
                    ReaderLog.e("fail to register,receiver =%s has Object ParameterizedType ", iReceiver);
                    return;
                } else if (type2 instanceof Class) {
                    register((Class) type2, iReceiver);
                    return;
                } else {
                    ReaderLog.e("fail to register,receiver =%s, type = %s is not Class ", iReceiver, type2);
                    return;
                }
            }
            ReaderLog.e("fail to register,receiver =%s has no ParameterizedType ", iReceiver);
            return;
        }
        ReaderLog.e("fail to register,receiver =%s has no generic interfaces ", iReceiver);
    }

    @Override // com.dragon.reader.lib.dispatcher.raw.IRawDataObservable
    public final synchronized <T> void register(Class<T> cls, IReceiver<T> iReceiver) {
        String name = cls.getName();
        this.b.put(iReceiver, name);
        Set<IReceiver> hashSet = this.a.get(name);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.a.put(name, hashSet);
        }
        hashSet.add(iReceiver);
    }
}
