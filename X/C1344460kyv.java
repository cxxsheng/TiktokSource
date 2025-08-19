package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action.MvThemeSchemaAction;
import com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action.ShopSchemaAction;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344460kyv {
    public static final RenamedArrayMap<Integer, Class<?>> LIZ;

    static {
        RenamedArrayMap<Integer, Class<?>> renamedArrayMap = new RenamedArrayMap<>();
        LIZ = renamedArrayMap;
        renamedArrayMap.put(13, C1349670l7K.class);
        renamedArrayMap.put(10, C1344450kyu.class);
        renamedArrayMap.put(19, C20703415t7.class);
        renamedArrayMap.put(20, ShopSchemaAction.class);
        renamedArrayMap.put(21, ShopSchemaAction.class);
        renamedArrayMap.put(38, ShopSchemaAction.class);
        renamedArrayMap.put(24, C1344520kz1.class);
        renamedArrayMap.put(43, C19251310Dc.class);
        renamedArrayMap.put(29, C942710aWw.class);
        renamedArrayMap.put(1, C942710aWw.class);
        renamedArrayMap.put(41, C1344470kyw.class);
        renamedArrayMap.put(23, C1344420kyr.class);
        renamedArrayMap.put(2, C1344420kyr.class);
        renamedArrayMap.put(3, C1344510kz0.class);
        renamedArrayMap.put(8, C1344510kz0.class);
        renamedArrayMap.put(4, C19395110na.class);
        renamedArrayMap.put(16, C19395110na.class);
        renamedArrayMap.put(31, C942620aWn.class);
        renamedArrayMap.put(5, C942620aWn.class);
        renamedArrayMap.put(35, C942620aWn.class);
        renamedArrayMap.put(36, C942620aWn.class);
        renamedArrayMap.put(49, C942620aWn.class);
        renamedArrayMap.put(17, C1344370kym.class);
        renamedArrayMap.put(7, C942700aWv.class);
        renamedArrayMap.put(9, C1344320kyh.class);
        renamedArrayMap.put(30, MvThemeSchemaAction.class);
        renamedArrayMap.put(46, C19395210nb.class);
        renamedArrayMap.put(50, C942750aX0.class);
        renamedArrayMap.put(47, C1344430kys.class);
        renamedArrayMap.put(53, C10D9.class);
        renamedArrayMap.put(54, C1349120l6R.class);
    }

    public static AbstractC942680aWt LIZ(Class clazz) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Object objNewInstance = clazz.getConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action.AbstractSchemaAction");
            return (AbstractC942680aWt) objNewInstance;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.f.sha.sca1.act1.sch36", "gact", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
