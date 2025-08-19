package X;

import com.bytedance.ies.web.jsbridge2.BaseMethod;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.PermissionConfig;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.ies.web.jsbridge2.SwitchConfigEnum;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0pYN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520200pYN {
    public final Set<String> LIZ;
    public final Set<String> LIZIZ;
    public final C1520250pYS LIZJ = JsBridge2.LJII.LIZ();
    public final PermissionConfig LIZLLL;
    public final boolean LJ;
    public IBridgePermissionConfigurator.OpenJsbPermissionValidator LJFF;
    public IBridgePermissionConfigurator.PermissionCheckingListener LJI;

    public final synchronized PermissionGroup LIZ(String str, BaseMethod baseMethod, List<TimeLineEvent> list) {
        if (this.LIZLLL == null) {
            C1519850pXo c1519850pXo = new C1519850pXo();
            c1519850pXo.LIZJ("null", "call_permission_group");
            c1519850pXo.LIZJ("null", "config");
            c1519850pXo.LIZ("label_permission_checker_null_config", list);
            return null;
        }
        C1520250pYS c1520250pYS = this.LIZJ;
        if (c1520250pYS != null) {
            C1520320pYZ c1520320pYZ = JsBridge2.LJIIJ;
            if ((c1520320pYZ.LIZ() == null || !c1520320pYZ.LIZ().LIZ(SwitchConfigEnum.PERMISSION_CONFIG_DEFAULT_FETCHED)) && !c1520250pYS.LJII) {
                C1519850pXo c1519850pXo2 = new C1519850pXo();
                c1519850pXo2.LIZJ("false", "config_repository_fetched");
                c1519850pXo2.LIZ("label_permission_checker_fetch", list);
                throw new PermissionConfig.IllegalRemoteConfigException("Permission configuration has not been fetched");
            }
        }
        C1520270pYU c1520270pYULIZJ = this.LIZLLL.LIZJ(str, list);
        if (c1520270pYULIZJ.LIZ == baseMethod.getPermissionGroup() && c1520270pYULIZJ.LIZ == PermissionGroup.SECURE) {
            if (!((HashSet) c1520270pYULIZJ.LIZIZ).contains(baseMethod.getName())) {
                return null;
            }
        }
        if (((HashSet) c1520270pYULIZJ.LIZJ).contains(baseMethod.getName())) {
            return null;
        }
        if (((HashSet) c1520270pYULIZJ.LIZIZ).contains(baseMethod.getName())) {
            return PermissionGroup.PRIVATE;
        }
        if (c1520270pYULIZJ.LIZ.compareTo(baseMethod.getPermissionGroup()) < 0) {
            return null;
        }
        return c1520270pYULIZJ.LIZ;
    }

    public C1520200pYN(PermissionConfig permissionConfig, Set<String> set, Set<String> set2, boolean z) {
        this.LIZLLL = permissionConfig;
        this.LIZ = new LinkedHashSet(set);
        this.LIZIZ = new LinkedHashSet(set2);
        this.LJ = z;
    }
}
