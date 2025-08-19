package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.comment.event.DefaultLandingPanel;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582760rBH implements InterfaceC1582650rB6<C1582770rBI, InterfaceC1582530rAu> {
    public static final C1582410rAi LJ = new InterfaceC1582530rAu() { // from class: X.0rAi
        @Override // X.InterfaceC1582530rAu
        public final void LJIIIZ(boolean z) {
        }
    };
    public AbstractC1582200rAN LIZ;
    public C1582770rBI LIZJ;
    public final InputSectionType LIZIZ = InputSectionType.CONTROL_LANDSCAPE;
    public final C1582850rBQ LIZLLL = new InterfaceC1582530rAu() { // from class: X.0rBQ
        @Override // X.InterfaceC1582530rAu
        public final void LJIIIZ(boolean z) {
            C1582770rBI c1582770rBI = this.LIZ.LIZJ;
            if (c1582770rBI != null) {
                c1582770rBI.LJII(z);
            }
        }
    };

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        String str;
        C1575360qzL c1575360qzL;
        boolean z;
        Integer num;
        C1575450qzU c1575450qzULJJJI;
        EditText editText;
        Editable text;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZ = panelBridge;
        View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4259, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        final C1582770rBI c1582770rBI = new C1582770rBI(this, viewInflate, panelBridge);
        c1582770rBI.c = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.e7g);
        c1582770rBI.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.red_dot);
        c1582770rBI.d = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.e6__res_0x7f0a25a6);
        c1582770rBI.j = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.e7j);
        c1582770rBI.k = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.e7f);
        c1582770rBI.l = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.e7p);
        c1582770rBI.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.ezu);
        c1582770rBI.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.ey0);
        c1582770rBI.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.e7c);
        c1582770rBI.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582770rBI.a, R.id.jo9);
        c1582770rBI.LJII(true);
        if (c1582770rBI.LJIIIIZZ() == null) {
            ImageView imageView = c1582770rBI.e;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1582770rBI.f3457m);
            sb.append(c1582770rBI.LJIIIIZZ());
            c1582770rBI.f3457m = StringBuilderCache.release(sb);
            C1575450qzU c1575450qzULJJJI2 = c1582770rBI.b.LJJJI();
            if (c1575450qzULJJJI2 != null && (c1575360qzL = c1575450qzULJJJI2.LJI) != null) {
                str = c1575360qzL.LJIILJJIL;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, DefaultLandingPanel.Emoji.getPanel())) {
                C289910BHu.LJ(c1582770rBI.LJIIIZ(), 3);
            }
            if (c1582770rBI.LJIIIZ().LIZ().intValue() < 3) {
                ImageView imageView2 = c1582770rBI.e;
                if (imageView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(imageView2);
                }
                PluginProperty<Integer> pluginPropertyLJIIIZ = c1582770rBI.LJIIIZ();
                C289910BHu.LJ(pluginPropertyLJIIIZ, Integer.valueOf(pluginPropertyLJIIIZ.LIZ().intValue() + 1));
            } else {
                ImageView imageView3 = c1582770rBI.e;
                if (imageView3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView3);
                }
            }
        }
        AbstractC1582200rAN abstractC1582200rAN = c1582770rBI.o.LIZ;
        if (abstractC1582200rAN != null && (editText = abstractC1582200rAN.LJIIIZ) != null && (text = editText.getText()) != null && text.length() == 0) {
            ImageButton imageButton = c1582770rBI.l;
            if (imageButton != null) {
                imageButton.setEnabled(false);
            }
            ImageButton imageButton2 = c1582770rBI.l;
            if (imageButton2 != null) {
                imageButton2.setClickable(false);
            }
            ImageButton imageButton3 = c1582770rBI.k;
            if (imageButton3 != null) {
                imageButton3.setEnabled(false);
            }
            ImageButton imageButton4 = c1582770rBI.k;
            if (imageButton4 != null) {
                imageButton4.setClickable(false);
            }
        }
        ImageButton imageButton5 = c1582770rBI.l;
        if (imageButton5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton5, new ACListenerS40S0100000_2(c1582770rBI.o, 750));
        }
        ImageButton imageButton6 = c1582770rBI.k;
        if (imageButton6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton6, new ACListenerS40S0100000_2(c1582770rBI.o, 751));
        }
        ImageButton imageButton7 = c1582770rBI.c;
        if (imageButton7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton7, new ACListenerS16S0200000_2(c1582770rBI.o, c1582770rBI, 139));
        }
        ImageButton imageButton8 = c1582770rBI.j;
        if (imageButton8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton8, new ACListenerS16S0200000_2(c1582770rBI.o, c1582770rBI, 140));
        }
        ImageButton imageButton9 = c1582770rBI.d;
        if (imageButton9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton9, new ACListenerS16S0200000_2(c1582770rBI.o, c1582770rBI, 141));
        }
        AbstractC1582200rAN abstractC1582200rAN2 = c1582770rBI.o.LIZ;
        if (abstractC1582200rAN2 != null && (c1575450qzULJJJI = abstractC1582200rAN2.LJJJI()) != null && c1575450qzULJJJI.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z && ((num = (Integer) C0C7H.LJIIJ().LIZIZ) == null || num.intValue() != 2)) {
            FrameLayout frameLayout = c1582770rBI.g;
            if (frameLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(frameLayout);
            }
            c1582770rBI.n = true;
        }
        c1582770rBI.b.LJIIJ(new TextWatcher() { // from class: X.0rBN
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Editable text2;
                EditText editText2 = c1582770rBI.b.LJIIIZ;
                if (editText2 != null && (text2 = editText2.getText()) != null) {
                    if (TextUtils.isEmpty(text2)) {
                        c1582770rBI.LJIIJJI(false);
                    } else {
                        c1582770rBI.LJIIJJI(true);
                    }
                }
            }
        });
        LiveAccessibilityHelper.LIZ(c1582770rBI.c, C1621630sBy.LJJIII(R.string.__res_0x7f118dbc));
        LiveAccessibilityHelper.LIZ(c1582770rBI.d, C1621630sBy.LJJIII(R.string.__res_0x7f118dba));
        LiveAccessibilityHelper.LIZIZ(c1582770rBI.l, C1621630sBy.LJJIII(R.string.__res_0x7f118dc3), true);
        LiveAccessibilityHelper.LIZIZ(c1582770rBI.k, C1621630sBy.LJJIII(R.string.__res_0x7f118db0), true);
        LiveAccessibilityHelper.LIZ(c1582770rBI.j, C1621630sBy.LJJIII(R.string.__res_0x7f118dc1));
        String strRelease = "emoji";
        if (c1582770rBI.n) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("emoji");
            sb2.append("|voice_to_text");
            strRelease = StringBuilderCache.release(sb2);
        }
        HashMap map = new HashMap();
        map.put("show_icon", strRelease);
        map.put("screen_type", "landscape");
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.buildVsRoomLog(null, map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_comment_expansion_module_show", map, IRoom.class, C274780Aj3.class);
        this.LIZJ = c1582770rBI;
        return viewInflate;
    }
}
