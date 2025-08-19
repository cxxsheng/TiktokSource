package Y;

import X.C06ZD;
import X.C1116204Ib;
import X.C1465105he;
import X.C1465205hf;
import X.C1465305hg;
import X.C1745020vOz;
import X.C1756906nc;
import X.C20635115i6;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AObjectS295S0100000_2 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        return ((LivePlayFragment) aObjectS295S0100000_2.l0).lambda$onFirstFrame$36((C06ZD) obj);
    }

    public static final Object invoke$2(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        return ((LivePlayFragment) aObjectS295S0100000_2.l0).lambda$saveBackRecordInfo$115((Bitmap) obj);
    }

    public static final Object invoke$4(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        return LivePlayFragment.lambda$onViewCreated$37((LinearLayout) aObjectS295S0100000_2.l0, (Boolean) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public AObjectS295S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$3(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        View view = (View) obj;
        ViewGroup viewGroup = (ViewGroup) aObjectS295S0100000_2.l0;
        if (viewGroup != null && view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            return null;
        }
        return null;
    }

    public AObjectS295S0100000_2(LivePlayFragment livePlayFragment, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = livePlayFragment;
        } else {
            this.l0 = livePlayFragment;
        }
    }

    public static final Object invoke$0(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        LiveMultiTabHandler.LJIILLIIL(((LivePlayFragment) aObjectS295S0100000_2.l0).getArguments());
        ((LivePlayFragment) aObjectS295S0100000_2.l0).stopRoom((String) obj);
        return null;
    }

    public static final Object invoke$9(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        LinearLayout linearLayout = (LinearLayout) aObjectS295S0100000_2.l0;
        if (((Boolean) obj).booleanValue()) {
            UIUtils.setViewVisibility(linearLayout, 8);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS295S0100000_2 aObjectS295S0100000_2, Object throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C1745020vOz.LJII((Context) aObjectS295S0100000_2.l0, R.string.__res_0x7f112c3b, 0, 12);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoRemoveExpiredVipSwitchView checkServerBeforeOpenVipEntryLimit error = ");
        sb.append(throwable);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        CommonItemView commonItemView;
        C20635115i6 c20635115i6 = (C20635115i6) aObjectS295S0100000_2.l0;
        Integer num = (Integer) obj;
        c20635115i6.getClass();
        if (num.intValue() == 0) {
            c20635115i6.uV();
            return null;
        }
        if (num.intValue() != 1 || (commonItemView = c20635115i6.u) == null) {
            return null;
        }
        commonItemView.performClick();
        return null;
    }

    public static final Object invoke$7(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        boolean z;
        boolean z2;
        C1465105he c1465105he = (C1465105he) obj;
        if (!((Activity) aObjectS295S0100000_2.l0).isFinishing() && c1465105he != null) {
            boolean z3 = false;
            if (c1465105he.LIZ.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shake_settings, Face2FaceSettingDialogFragment show setShakeSettingStatus ");
            sb.append(z);
            ALog.i("f2f_shake", StringBuilderCache.release(sb));
            C1465205hf c1465205hf = C1465205hf.LIZLLL;
            c1465205hf.LIZLLL(c1465105he.LIZ, AccountProxyService.userService().getCurUserId());
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (c1465105he.LIZIZ.intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1465205hf.LIZJ(curUserId, z2);
            if (c1465105he.LIZ.intValue() == 0) {
                z3 = true;
            }
            EventBusWrapper.post(new C1465305hg(z3));
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS295S0100000_2 aObjectS295S0100000_2, Object obj) {
        C1116204Ib c1116204Ib = (C1116204Ib) aObjectS295S0100000_2.l0;
        C06ZD c06zd = (C06ZD) obj;
        HashMap map = new HashMap();
        Room room = c1116204Ib.LJIJ;
        if (room != null) {
            map.put("vr_type", String.valueOf(room.getVRType()));
        }
        map.put("is_vr_machine", VrUtils.LJIIJJI(c1116204Ib.LJIIZILJ));
        if (C1756906nc.LJIIJJI() != null) {
            C1756906nc.LJIIJJI().LJJ(c1116204Ib.LJIIZILJ, map);
        }
        c06zd.LIZIZ("livesdk_live_machine_play", map);
        c06zd.LIZIZ("livesdk_live_content_play", null);
        return null;
    }
}
