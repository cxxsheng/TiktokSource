package X;

import X.C1063050df2;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupModule$initEvent$2;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupModule$initEvent$4;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupViewModel;
import com.ss.android.ugc.aweme.im.group.api.exp.IMComment2GroupCloseChatroomOpenKeyboard;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0df7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063100df7 extends BaseCmtInputModule<C1063050df2, Mention2GroupViewModel> {

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f2880m;
    public Animation n;
    public boolean o;
    public String p;
    public boolean q;
    public final C1063120df9 r;

    public final void LJJIJ(boolean z) {
        Animation animation;
        DuxTextView duxTextView;
        if (z) {
            DuxTextView duxTextView2 = this.f2880m;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            if (!this.o && (animation = this.n) != null && (duxTextView = this.f2880m) != null) {
                duxTextView.startAnimation(animation);
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.f2880m;
        if (duxTextView3 != null) {
            duxTextView3.clearAnimation();
        }
        this.o = false;
        DuxTextView duxTextView4 = this.f2880m;
        if (duxTextView4 == null) {
            return;
        }
        duxTextView4.setVisibility(8);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseHalfEvent(CloseHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh comment Mention2GroupModule onCloseHalfEvent ");
        sb.append(event.getSessionId());
        sb.append(' ');
        sb.append(event.getEnterFrom());
        C1053070dOw.LIZIZ(StringBuilderCache.release(sb)).LIZLLL();
        if (!((Boolean) IMComment2GroupCloseChatroomOpenKeyboard.LIZ.getValue()).booleanValue()) {
            return;
        }
        C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
        C1055690dTA c1055690dTA = this.e;
        c1036370cy0.getClass();
        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA);
        if (interfaceC1049550dJGLIZ != null) {
            interfaceC1049550dJGLIZ.openKeyboard(true, 300L, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f2880m = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qqn);
        LJJIJ(false);
        InterfaceC1058400dXX interfaceC1058400dXXLJJIIJ = LJJIIJ();
        if (interfaceC1058400dXXLJJIIJ != null) {
            interfaceC1058400dXXLJJIIJ.g51(this.r);
        }
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupModule$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1063050df2) obj).LIZ;
            }
        }, new Mention2GroupModule$initEvent$2(this, null));
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupModule$initEvent$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1063050df2) obj).LIZJ;
            }
        }, new Mention2GroupModule$initEvent$4(this, null));
        if (C1041280d5v.LIZLLL(this.e.g)) {
            DuxTextView duxTextView = this.f2880m;
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJJ().getResources(), R.color.__res_0x7f0601ad));
            }
            DuxTextView duxTextView2 = this.f2880m;
            if (duxTextView2 != null) {
                duxTextView2.setBackgroundResource(R.drawable.__res_0x7f0807f7);
            }
        } else {
            DuxTextView duxTextView3 = this.f2880m;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJJ().getResources(), R.color.__res_0x7f0601ae));
            }
            DuxTextView duxTextView4 = this.f2880m;
            if (duxTextView4 != null) {
                duxTextView4.setBackgroundResource(R.drawable.__res_0x7f0807f6);
            }
        }
        try {
            this.n = AnimationUtils.loadAnimation(LJJ(), R.anim.__res_0x7f0104b6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.groupchat.mention2group.Mention2GroupModule", "initAnmitation", "java/lang/Exception", ProfileManager.VERSION);
            this.n = null;
            C1053070dOw.LIZ("zyh comment Mention2GroupModule initAnmitation error").LIZLLL();
        }
        Animation animation = this.n;
        if (animation != null) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0dfA
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation2) {
                    this.a.o = false;
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation2) {
                    this.a.o = true;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0df9] */
    public C1063100df7(C1055690dTA inputContext, final Mention2GroupViewModel viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.p = "none";
        this.r = new InterfaceC1063170dfE() { // from class: X.0df9
            @Override // X.InterfaceC1063170dfE
            public final void LIZ(String uid, boolean z) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Mention2GroupViewModel.ol1(viewModel, "update_scene_mention_change", uid, Boolean.valueOf(z), null, 8);
            }
        };
    }
}
