package com.bytedance.android.livesdk.chatroom.roommanage.blockword;

import X.C04YG;
import X.C05F3;
import X.C07QQ;
import X.C1303204wd;
import X.C1368105Gy;
import X.C1460880o0h;
import X.C1483580obJ;
import X.C1621630sBy;
import X.C1878407Hf;
import X.C1IDP;
import X.C289910BHu;
import X.C958790aws;
import X.InterfaceC1702306eo;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.roommanage.blockword.presenter.BlockWordFlowPresenter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class BlockWordFlowController implements C1IDP {
    public static final int LJIL = UtilityKotlinExtentionsKt.LJIIJ(484);
    public static final int LJJ = UtilityKotlinExtentionsKt.LJIIJ(354);
    public final View LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Context LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final TextView LJI;
    public final FlowLayout LJII;
    public final View LJIIIIZZ;
    public final EditText LJIIIZ;
    public final TextView LJIIJ;
    public final ImageView LJIIJJI;
    public final View LJIIL;
    public final BlockWordFlowPresenter LJIILIIL;
    public final HashMap<Integer, BlockWordItemViewController> LJIILJJIL;
    public C1483580obJ LJIILL;
    public boolean LJIILLIIL;
    public final C1878407Hf LJIIZILJ;
    public final boolean LJIJ;
    public boolean LJIJI;
    public final C07QQ LJIJJ;
    public final C1460880o0h LJIJJLI;

    @Override // X.C1IDP
    public final void LIZIZ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    public final void LJIIIZ() {
        this.LJIILLIIL = true;
        this.LJIIZILJ.LIZ(RxBus.LIZJ().LIZIZ(C1483580obJ.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1069), 471)));
    }

    public final void LJIIJ() {
        C1483580obJ c1483580obJ = this.LJIILL;
        if (c1483580obJ != null && c1483580obJ.LIZIZ) {
            if (this.LIZJ) {
                LJII(false);
            }
            RxBus.LIZJ().LIZ(new C1483580obJ(c1483580obJ.LIZ, false));
        }
        this.LJIILLIIL = false;
        this.LJIILIIL.LIZLLL.clear();
        this.LJIIZILJ.dispose();
    }

    public final void LJIIIIZZ() {
        boolean z;
        boolean z2;
        int i;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && roomContextLIZLLL.Fo1()) {
            z = true;
        } else {
            z = false;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.BLOCK_WORD_PANNEL_TIPS_SHOW;
        if (pluginProperty.LIZ().booleanValue() && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        View view = this.LJ;
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        C289910BHu.LJ(pluginProperty, Boolean.FALSE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJFF, C05F3.LIZ(500L, new ALambdaS914S0100000_30(this, 1068)));
        this.LJII.setItemSpacing(UtilityKotlinExtentionsKt.LJIIJ(8));
        this.LJII.setLineSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
        LJIIJJI("");
        this.LJIIIZ.setHint(this.LIZLLL.getString(R.string.__res_0x7f11916f, 10));
        this.LJIIIZ.setOnEditorActionListener(this.LJIJJ);
        this.LJIIIZ.setFilters(new C1368105Gy[]{new C1368105Gy(10, this.LIZLLL.getString(R.string.__res_0x7f11916d))});
        this.LJIIIZ.addTextChangedListener(this.LJIJJLI);
        LiveAccessibilityHelper.LIZIZ(this.LJFF, C1621630sBy.LJJIII(R.string.__res_0x7f118df5), true);
    }

    @Override // X.C1IDP
    public final void LJ(Throwable throwable) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ExceptionUtils.handleException(C1621630sBy.LJI(), throwable, R.string.__res_0x7f11a781);
    }

    public static final class BlockWordItemViewController {
        public final View LIZ;
        public final BlockWordFlowPresenter LIZIZ;
        public final TextView LIZJ;
        public final View LIZLLL;

        public final void LIZ(C958790aws blockWord) {
            Intrinsics.checkNotNullParameter(blockWord, "blockWord");
            this.LIZJ.setText(blockWord.LIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, C05F3.LIZ(500L, new ALambdaS503S0200000_30(this, blockWord, NitaOptAB.OPEN_ALL)));
        }

        public BlockWordItemViewController(View itemView, BlockWordFlowPresenter blockWordPresenter) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(blockWordPresenter, "blockWordPresenter");
            this.LIZ = itemView;
            this.LIZIZ = blockWordPresenter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1sj_res_0x7f0ab4ac);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ce__res_0x7f0a1410);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
    }

    @Override // X.C1IDP
    public final void LIZJ(Throwable throwable) throws Resources.NotFoundException {
        String str;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!(throwable instanceof ApiServerException)) {
            return;
        }
        switch (((ApiException) throwable).getErrorCode()) {
            case 80070:
                str = "limited";
                break;
            case 80071:
                str = "illegal";
                break;
            case 80072:
                str = "lengthy";
                break;
            case 80073:
                str = "existed";
                break;
            default:
                str = "other";
                break;
        }
        ExceptionUtils.handleException(C1621630sBy.LJI(), throwable, R.string.__res_0x7f11a781);
        LiveRoomManageAppLogger.LJJIIJ(str, this.LJIJ);
    }

    @Override // X.C1IDP
    public final void LJI(C958790aws blockWord) {
        View view;
        Intrinsics.checkNotNullParameter(blockWord, "blockWord");
        BlockWordItemViewController blockWordItemViewController = this.LJIILJJIL.get(Integer.valueOf(blockWord.LIZIZ()));
        if (blockWordItemViewController != null && (view = blockWordItemViewController.LIZ) != null) {
            this.LJIILJJIL.remove(Integer.valueOf(blockWord.LIZIZ()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJII, view);
            LiveRoomManageAppLogger.LJJIFFI(blockWord.LIZ(), this.LJIJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void LJII(boolean z) {
        int i;
        View view;
        ViewGroup viewGroupLJIILLIIL;
        if (z) {
            i = LJJ;
        } else {
            i = LJIL;
        }
        ?? parent = this.LIZ.getParent();
        while (true) {
            view = null;
            if (parent == 0) {
                break;
            }
            if (parent instanceof ViewPager) {
                View view2 = (View) parent;
                if (view2 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view2)) != null) {
                    LayoutParamExtensionsKt.LJIIJ(viewGroupLJIILLIIL, i);
                }
            } else {
                parent = parent.getParent();
            }
        }
        for (View parent2 = this.LIZ.getParent(); parent2 != 0; parent2 = parent2.getParent()) {
            if (parent2 instanceof ViewPager) {
                view = parent2;
            }
        }
        if (view != null) {
            LayoutParamExtensionsKt.LJIIJ(view, i);
        }
    }

    public final void LJIIJJI(CharSequence charSequence) {
        int length;
        if (charSequence != null) {
            length = charSequence.length();
        } else {
            length = 0;
        }
        TextView textView = this.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(length);
        sb.append("/10)");
        textView.setText(StringBuilderCache.release(sb));
        if (length == 10) {
            this.LJIIJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        } else {
            this.LJIIJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3D000000"));
        }
    }

    @Override // X.C1IDP
    public final void LIZLLL(C958790aws blockWord) throws Throwable {
        Intrinsics.checkNotNullParameter(blockWord, "blockWord");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZLLL), R.layout.__res_0x7f0d3ebc, this.LJII, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        BlockWordItemViewController blockWordItemViewController = new BlockWordItemViewController(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LJIILIIL);
        this.LJII.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        blockWordItemViewController.LIZ(blockWord);
        this.LJIILJJIL.put(Integer.valueOf(blockWord.LIZIZ()), blockWordItemViewController);
        C1303204wd.LIZ(this.LIZLLL, this.LJIIIZ);
        LiveRoomManageAppLogger.LJJIII(blockWord.LIZ(), this.LJIJ);
    }

    @Override // X.C1IDP
    public final void LJFF(List<C958790aws> words) throws Throwable {
        Intrinsics.checkNotNullParameter(words, "words");
        if (this.LJIJI) {
            return;
        }
        this.LJIJI = true;
        for (C958790aws c958790aws : words) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZLLL), R.layout.__res_0x7f0d3ebc, this.LJII, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            BlockWordItemViewController blockWordItemViewController = new BlockWordItemViewController(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LJIILIIL);
            this.LJII.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            blockWordItemViewController.LIZ(c958790aws);
            this.LJIILJJIL.put(Integer.valueOf(c958790aws.LIZIZ()), blockWordItemViewController);
        }
    }

    @Override // X.C1IDP
    public final void LIZ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(i);
        sb.append('/');
        sb.append(i2);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 24050);
            sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119170));
            sb2.append(' ');
            sb2.append(strRelease);
            strRelease = StringBuilderCache.release(sb2);
        }
        this.LJI.setText(strRelease);
        if (i >= i2) {
            this.LJIIJJI.setAlpha(0.5f);
            this.LJFF.setEnabled(false);
        } else {
            this.LJIIJJI.setAlpha(1.0f);
            this.LJFF.setEnabled(true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.07QQ] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0o0h] */
    public BlockWordFlowController(View rootView, Room room, boolean z, boolean z2) {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = rootView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b1i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1sk_res_0x7f0ab4ad);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b1f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJII = (FlowLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b1h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b1g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIIZ = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2hd_res_0x7f0ab932);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIJJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sxi);
        this.LJIILIIL = new BlockWordFlowPresenter(this, room);
        this.LJIILJJIL = new HashMap<>();
        this.LJIIZILJ = new C1878407Hf();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJIJ = zBooleanValue;
        this.LJIJJ = new TextView.OnEditorActionListener() { // from class: X.07QQ
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    if (!NetworkUtils.isNetworkAvailable(textView.getContext())) {
                        ToastUtil.centerToast(R.string.__res_0x7f11947c);
                        return false;
                    }
                    String string = textView.getText().toString();
                    if (string.length() != 0 && !StringsKt__StringsKt.isBlank(string)) {
                        this.a.LJIILIIL.LIZ(StringsKt__StringsKt.trim((CharSequence) textView.getText().toString()).toString());
                        textView.setText("");
                        return true;
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f11a3b8);
                }
                return false;
            }
        };
        this.LJIJJLI = new TextWatcherAdapter() { // from class: X.0o0h
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.a.LJIIJJI(charSequence);
            }
        };
    }
}
