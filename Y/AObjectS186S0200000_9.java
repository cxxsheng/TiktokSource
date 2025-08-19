package Y;

import X.C1G59;
import X.C426640GhP;
import X.C433190Gry;
import X.InterfaceC433860Gt3;
import Y.ACListenerS202S0000000_9;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class AObjectS186S0200000_9 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS186S0200000_9 aObjectS186S0200000_9, Object obj) {
        final InterfaceC433860Gt3 interfaceC433860Gt3 = (InterfaceC433860Gt3) aObjectS186S0200000_9.l0;
        final Context context = (Context) aObjectS186S0200000_9.l1;
        final List list = (List) obj;
        CreativePermissionManager.LJJIIJ();
        C1G59.LJI(C433190Gry.LIZIZ, "reuse mv support runtime permission");
        CreativePermissionManager.LJJI((FragmentActivity) context, (String[]) list.toArray(new String[0]), 11, new PermissionResultListener() { // from class: X.0GtO
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List list2, List list3) {
                final InterfaceC433860Gt3 interfaceC433860Gt32 = interfaceC433860Gt3;
                List list4 = list;
                final Context context2 = context;
                if (list2.isEmpty() && list3.isEmpty()) {
                    C1G59.LJI(C433190Gry.LIZIZ, "reuse mv permission is empty!");
                    interfaceC433860Gt32.LIZIZ();
                    return;
                }
                if (!list3.isEmpty()) {
                    if (Build.VERSION.SDK_INT >= 34 && list4.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !list3.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                        C1G59.LJI(C433190Gry.LIZIZ, "reuse mv permission is partial");
                        interfaceC433860Gt32.LIZIZ();
                        return;
                    }
                    C1G59.LJI(C433190Gry.LIZIZ, "reuse mv deny permission");
                    final boolean zLJIJI = CreativePermissionManager.LJIJI(context2, (String[]) list3.toArray(new String[0]));
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZ = context2.getApplicationContext().getResources().getString(R.string.__res_0x7f11065f);
                    c1drd.LIZ(context2.getApplicationContext().getResources().getString(R.string.__res_0x7f110cca), new ACListenerS202S0000000_9(0));
                    c1drd.LIZIZ(context2.getApplicationContext().getResources().getString(R.string.__res_0x7f111e64), new DialogInterface.OnClickListener() { // from class: X.0GtP
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            boolean z2 = zLJIJI;
                            Context context3 = context2;
                            InterfaceC433860Gt3 interfaceC433860Gt33 = interfaceC433860Gt32;
                            if (z2) {
                                ToolsLogUtil.LIZ("reuse support open setting activity");
                                CreativePermissionManager.LJJ(context3, "storage");
                            } else {
                                C1G59.LIZJ(C433190Gry.LIZIZ, "reuse not support open setting activity");
                                C434060GtN.LIZ(context3, interfaceC433860Gt33);
                            }
                        }
                    });
                    CreativeStyleDialogFactory.LIZ(context2, 1601, c1drd).show();
                    interfaceC433860Gt32.LIZ();
                    return;
                }
                C1G59.LIZJ(C433190Gry.LIZIZ, "reuse mv allow permission");
                interfaceC433860Gt32.LIZIZ();
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS186S0200000_9 aObjectS186S0200000_9, Object obj) {
        C426640GhP c426640GhP = (C426640GhP) aObjectS186S0200000_9.l0;
        AwemeDraft awemeDraft = (AwemeDraft) aObjectS186S0200000_9.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        c426640GhP.getClass();
        eventMapBuilder.appendParam("draft_cnt", 1);
        eventMapBuilder.appendParam("creation_id", awemeDraft.LJJIII());
        eventMapBuilder.appendParam("enter_method", "single_delete");
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilder.appendParam("redpacket_video_cnt", awemeDraft.LLJJJJ() ? 1 : 0);
        return null;
    }

    public static final Object invoke$2(AObjectS186S0200000_9 aObjectS186S0200000_9, Object obj) {
        Effect effect = (Effect) aObjectS186S0200000_9.l0;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aObjectS186S0200000_9.l1;
        HashMap map = new HashMap();
        map.put("prop_id", effect.getEffectId());
        map.put("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        map.put("creation_id", shortVideoContext.F);
        ((EventMapBuilder) obj).appendParam((Map<? extends String, ? extends String>) map);
        return null;
    }

    public AObjectS186S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
