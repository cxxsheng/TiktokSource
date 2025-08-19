package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.ParamPredicate;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.entity.Type;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20782416Dz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String event, Map simpleConfigMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(simpleConfigMap, "simpleConfigMap");
        try {
            String path = O.C("bandage/router/simple/", event, ".json");
            Intrinsics.checkNotNullParameter(path, "path");
            String absolutePath = new File(C16E5.LIZIZ, path).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String strLIZIZ = C0HPY.LIZIZ(absolutePath);
            if (!TextUtils.isEmpty(strLIZIZ)) {
                Intrinsics.checkNotNull(strLIZIZ);
                List list = GsonUtil.toList(strLIZIZ, ParamPredicate[].class);
                if (list != null) {
                    simpleConfigMap.put(event, list);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.mob3.sim67", "lomsimcon", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static C20782316Dy LIZIZ(Params params, String event, List simpleConfig) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(simpleConfig, "simpleConfig");
        Iterator it = simpleConfig.iterator();
        StringBuilder sb = null;
        StringBuilder sb2 = null;
        while (true) {
            String strValueOf = "";
            if (it.hasNext()) {
                ParamPredicate paramPredicate = (ParamPredicate) it.next();
                String name = paramPredicate.getName();
                if (name == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("朴素校验配置错误, ");
                    sb3.append(event);
                    sb3.append("中存在空name!");
                    String strRelease = StringBuilderCache.release(sb3);
                    return new C20782316Dy(false, new C20299414Of(strRelease, strRelease), Type.CONFIG, 4);
                }
                int iLIZJ = C16E2.LIZJ(params, paramPredicate, false);
                if (iLIZJ > 2) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("朴素校验配置错误, ");
                    sb4.append(event);
                    sb4.append((char) 30340);
                    sb4.append(name);
                    sb4.append("配置错误, ");
                    sb4.append(C16E2.LIZ(iLIZJ));
                    sb4.append('!');
                    String strRelease2 = StringBuilderCache.release(sb4);
                    return new C20782316Dy(false, new C20299414Of(strRelease2, strRelease2), Type.CONFIG, 4);
                }
                if (iLIZJ == 2) {
                    if (params.has(name)) {
                        strValueOf = String.valueOf(params.get(name));
                    }
                    if (sb2 == null) {
                        sb2 = new StringBuilder("埋点参数朴素校验失败!!");
                    }
                    if (sb == null) {
                        sb = new StringBuilder("埋点参数朴素校验失败!!");
                    }
                    sb2.append("\n" + event + (char) 30340 + name + "参数值为: " + strValueOf);
                    sb.append("\n" + event + (char) 30340 + name + "参数值为: " + strValueOf);
                    String errorMsg = paramPredicate.getErrorMsg();
                    if (errorMsg != null && errorMsg.length() != 0) {
                        Intrinsics.checkNotNull(errorMsg);
                        sb2.append("。" + errorMsg);
                    }
                }
            } else {
                if (sb != null) {
                    String strValueOf2 = String.valueOf(sb2);
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return new C20782316Dy(false, new C20299414Of(strValueOf2, string), Type.VERIFY, 4);
                }
                return new C20782316Dy(true, new C20299414Of("", ""), (Type) null, 12);
            }
        }
    }
}
