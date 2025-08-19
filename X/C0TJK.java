package X;

import android.content.DialogInterface;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelResult;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0TJK, reason: invalid class name */
/* loaded from: classes11.dex */
public class C0TJK {
    public LifecycleOwner LIZ;
    public String LIZIZ;
    public Aweme LIZJ;
    public boolean LJI;
    public Boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public Function0<Boolean> LJIIJJI;
    public Function1<? super PermissionPanelResult, Unit> LJIILIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public DialogInterface.OnDismissListener LJIJJLI;
    public PermissionAwemeType LIZLLL = PermissionAwemeType.NORMAL;
    public int LJ = PermissionItemType.NONE.getValue();
    public PermissionPanelScene LJFF = PermissionPanelScene.DETAIL;
    public int LJII = -1;
    public List<PermissionItemType> LJIIL = new ArrayList();
    public List<String> LJIILJJIL = new ArrayList();
    public List<User> LJIILL = new ArrayList();
    public List<User> LJIILLIIL = new ArrayList();
    public Map<String, ? extends Object> LJIJJ = new LinkedHashMap();
}
