package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.applog.db.ColName;
import com.ss.android.common.applog.db.SQLColMissException;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0wGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1778320wGh {
    public static HashSet<Class> checkedSet;
    public static boolean debug;

    public static void throwException(final RuntimeException runtimeException) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseItem_throwException");
        transmitHandler.post(new Runnable() { // from class: X.0wGi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                throw runtimeException;
            }
        });
    }

    private Set<String> getAllColNames(Class cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        HashSet hashSet = new HashSet();
        for (Field field : declaredFields) {
            String name = field.getName();
            ColName colName = (ColName) field.getAnnotation(ColName.class);
            if (colName == null || ((name = colName.value()) != null && name.length() != 0)) {
                hashSet.add(name);
            }
        }
        return hashSet;
    }

    public void checkSQLComplete(String str, String str2, String str3) {
        if (debug && str != null && str.length() > 0) {
            synchronized (C1778320wGh.class) {
                if (checkedSet == null) {
                    checkedSet = new HashSet<>();
                }
                if (checkedSet.contains(getClass())) {
                    return;
                }
                Set<String> allColNames = getAllColNames(getClass());
                String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                HashSet hashSet = new HashSet();
                for (String str4 : strArrSplit) {
                    if (str4 != null && str4.length() > 0) {
                        hashSet.add(str4);
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    allColNames.remove((String) it.next());
                }
                if (allColNames.size() > 0) {
                    throwException(new SQLColMissException("field " + str2 + " and method " + str3 + " need update,miss " + allColNames));
                }
            }
        }
    }
}
