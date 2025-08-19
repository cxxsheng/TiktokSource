package X;

import O.O;
import Y.ACListenerS6S1300000_22;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce_challenge_api.model.PageType;
import com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceFlyBoxDelegate;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceCheckboxLayout;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceWrapContentRemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.TaskButtonStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxFloatView;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328840kZj implements InterfaceC1330150kbq {
    public static final /* synthetic */ int LJJIIJ = 0;
    public View LIZ;
    public CheckableImageView LIZIZ;
    public DmtTextView LIZJ;
    public ViewStub LIZLLL;
    public View LJ;
    public ViewPager LJFF;
    public ViewStub LJI;
    public View LJII;
    public CommerceWrapContentRemoteImageView LJIIIIZZ;
    public ViewStub LJIIIZ;
    public View LJIIJ;
    public DmtTextView LJIIJJI;
    public ImageView LJIIL;
    public ViewStub LJIILIIL;
    public CommerceCheckboxLayout LJIILJJIL;
    public C05FI LJIILL;
    public Context LJIILLIIL;
    public FrameLayout LJIIZILJ;
    public View LJIJ;
    public C776950UTa LJIJI;
    public Challenge LJIJJ;
    public C1328810kZg LJIJJLI;
    public ViewStub LJIL;
    public View LJJ;
    public List<? extends Aweme> LJJI;
    public final C1328720kZX LJJIFFI;
    public final C05SB LJJII;
    public CommerceFlyBoxDelegate LJJIII;

    @Override // X.InterfaceC1330150kbq
    public final void LJIIL() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x04d6, code lost:
    
        if (r1.intValue() == 2) goto L120;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04da A[PHI: r9
      0x04da: PHI (r9v7 int) = (r9v9 int), (r9v10 int) binds: [B:125:0x0270, B:263:0x04d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0858  */
    /* JADX WARN: Type inference failed for: r1v256, types: [X.08Xw] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.graphics.drawable.Drawable, android.util.AttributeSet] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // X.InterfaceC1330150kbq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.aweme.discover.model.Challenge r35, java.lang.String r36, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r37, androidx.lifecycle.Lifecycle r38, com.ss.android.ugc.aweme.discover.model.SimpleAdInfo r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1328840kZj.LJIIIIZZ(com.ss.android.ugc.aweme.discover.model.Challenge, java.lang.String, java.util.List, androidx.lifecycle.Lifecycle, com.ss.android.ugc.aweme.discover.model.SimpleAdInfo):void");
    }

    @Override // X.InterfaceC1330150kbq
    public final void LIZ() {
        InterfaceC1328910kZq interfaceC1328910kZq;
        CommerceFlyBoxDelegate commerceFlyBoxDelegate = this.LJJIII;
        if (commerceFlyBoxDelegate != null && (interfaceC1328910kZq = commerceFlyBoxDelegate.LIZIZ) != null) {
            interfaceC1328910kZq.LIZ();
        }
    }

    @Override // X.InterfaceC1330150kbq
    public final void onScrollEnd() {
        InterfaceC1328910kZq interfaceC1328910kZq;
        CommerceFlyBoxDelegate commerceFlyBoxDelegate = this.LJJIII;
        if (commerceFlyBoxDelegate != null && (interfaceC1328910kZq = commerceFlyBoxDelegate.LIZIZ) != null) {
            interfaceC1328910kZq.LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kZX] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.05SB] */
    public C1328840kZj() {
        new RecyclerView.ItemDecoration() { // from class: X.05SA
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.left = UnitUtils.dp2px(0.0d);
                }
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount() - 1;
                } else {
                    itemCount = -1;
                }
                if (childAdapterPosition == itemCount) {
                    outRect.left = UnitUtils.dp2px(0.0d);
                } else {
                    outRect.right = UnitUtils.dp2px(6.0d);
                }
            }
        };
        this.LJJIFFI = new InterfaceC1366005Gd() { // from class: X.0kZX
            @Override // X.InterfaceC1366005Gd
            public final void LIZ(int i, Aweme aweme) {
                String cid;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                C1257830ijC.LIZ.LIZ().LJIILL(this.LIZ.LJIIZILJ(), this.LIZ.LJJI, aweme);
                C1328840kZj c1328840kZj = this.LIZ;
                c1328840kZj.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Challenge challenge = c1328840kZj.LJIJJ;
                if (challenge != null) {
                    cid = challenge.getCid();
                } else {
                    cid = null;
                }
                eventMapBuilderNewBuilder.appendParam("challenge_id", cid);
                eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                eventMapBuilderNewBuilder.appendParam("order", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_challenge_video_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceHeaderDelegate", "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceHeaderDelegate", "sendClickVideoCardEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
            }
        };
        this.LJJII = new RecyclerView.ItemDecoration() { // from class: X.05SB
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.left = UnitUtils.dp2px(0.0d);
                }
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount() - 1;
                } else {
                    itemCount = -1;
                }
                if (childAdapterPosition == itemCount) {
                    outRect.left = UnitUtils.dp2px(0.0d);
                } else {
                    outRect.right = UnitUtils.dp2px(6.0d);
                }
            }
        };
    }

    @Override // X.InterfaceC1330150kbq
    public final void LIZIZ() {
        InterfaceC1328910kZq interfaceC1328910kZq;
        View view;
        CommerceFlyBoxDelegate commerceFlyBoxDelegate = this.LJJIII;
        if (commerceFlyBoxDelegate != null && (interfaceC1328910kZq = commerceFlyBoxDelegate.LIZIZ) != null && (view = interfaceC1328910kZq.getView()) != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1330150kbq
    public final void LIZLLL() {
        InterfaceC1328910kZq interfaceC1328910kZq;
        View view;
        CommerceFlyBoxDelegate commerceFlyBoxDelegate = this.LJJIII;
        if (commerceFlyBoxDelegate != null && (interfaceC1328910kZq = commerceFlyBoxDelegate.LIZIZ) != null && (view = interfaceC1328910kZq.getView()) != null) {
            view.setVisibility(0);
        }
    }

    public final FragmentActivity LJIIZILJ() {
        Context context = this.LJIILLIIL;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Activity activity = ViewUtils.getActivity(context);
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) activity;
    }

    public final int LJIJ() {
        C776950UTa c776950UTa = this.LJIJI;
        if (c776950UTa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderParam");
            c776950UTa = null;
        }
        if (c776950UTa.LIZJ == PageType.TYPE_COMMERCE) {
            return UnitUtils.dp2px(16.0d);
        }
        return UnitUtils.dp2px(12.0d);
    }

    @Override // X.InterfaceC1330150kbq
    public final void onDestroy() {
        DmtTextView dmtTextView;
        CommerceFlyBoxDelegate commerceFlyBoxDelegate = this.LJJIII;
        if (commerceFlyBoxDelegate != null && commerceFlyBoxDelegate.LIZLLL && (dmtTextView = commerceFlyBoxDelegate.LIZ) != null) {
            TimonTransmit.android_view_View_removeCallbacks(dmtTextView, (Runnable) commerceFlyBoxDelegate.LJ.getValue());
        }
    }

    public final void LJIJJLI() {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CommerceChallengeTask commerceChallengeTask;
        String lotterySchema;
        String text;
        DmtTextView dmtTextView;
        View view2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        FlyBoxFloatView flyBoxFloatViewLJ;
        Context context;
        String lotterySchema2;
        DmtTextView dmtTextView2;
        Context context2 = null;
        if (this.LJJIII == null) {
            CommerceFlyBoxDelegate commerceFlyBoxDelegate = new CommerceFlyBoxDelegate();
            this.LJJIII = commerceFlyBoxDelegate;
            C776950UTa c776950UTa = this.LJIJI;
            if (c776950UTa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderParam");
                c776950UTa = null;
            }
            commerceFlyBoxDelegate.LJII = c776950UTa.LIZIZ;
        }
        CommerceFlyBoxDelegate commerceFlyBoxDelegate2 = this.LJJIII;
        if (commerceFlyBoxDelegate2 != null) {
            View view3 = this.LJIJ;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParent");
                view3 = null;
            }
            Challenge challenge = this.LJIJJ;
            if (challenge != null && (commerceChallengeTask = challenge.getCommerceChallengeTask()) != null) {
                commerceFlyBoxDelegate2.LJI = challenge.getCid();
                if (commerceFlyBoxDelegate2.LIZ == null) {
                    if (view3 != null) {
                        dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cfq);
                    } else {
                        dmtTextView2 = null;
                    }
                    commerceFlyBoxDelegate2.LIZ = dmtTextView2;
                }
                if (commerceChallengeTask.getTaskButtonStruct() == null && ((lotterySchema2 = commerceChallengeTask.getLotterySchema()) == null || lotterySchema2.length() == 0)) {
                    DmtTextView dmtTextView3 = commerceFlyBoxDelegate2.LIZ;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(8);
                    }
                } else {
                    DmtTextView dmtTextView4 = commerceFlyBoxDelegate2.LIZ;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setVisibility(0);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("task_id", commerceChallengeTask.getId());
                    eventMapBuilderNewBuilder.appendParam("tag_id", challenge.getCid());
                    eventMapBuilderNewBuilder.appendParam("page_type", "tag_detail");
                    eventMapBuilderNewBuilder.appendParam("enter_from", commerceFlyBoxDelegate2.LJII);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_xiaofeihe_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceFlyBoxDelegate", "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceFlyBoxDelegate", "bindFlyBox", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/discover/model/Challenge;)V", "0");
                    Keva keva = (Keva) commerceFlyBoxDelegate2.LIZJ.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(commerceFlyBoxDelegate2.LJI);
                    sb.append("_has_show_fly_box_guide");
                    if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                        commerceFlyBoxDelegate2.LIZLLL = true;
                        commerceFlyBoxDelegate2.LJFF = commerceChallengeTask.getLotteryGuideSchema();
                        DmtTextView dmtTextView5 = commerceFlyBoxDelegate2.LIZ;
                        if (dmtTextView5 != null) {
                            TimonTransmit.android_view_View_postDelayed(dmtTextView5, (Runnable) commerceFlyBoxDelegate2.LJ.getValue(), 5000L);
                        }
                    }
                    TaskButtonStruct taskButtonStruct = commerceChallengeTask.getTaskButtonStruct();
                    if (taskButtonStruct != null && (text = taskButtonStruct.getText()) != null && (dmtTextView = commerceFlyBoxDelegate2.LIZ) != null) {
                        dmtTextView.setText(text);
                    }
                    TaskButtonStruct taskButtonStruct2 = commerceChallengeTask.getTaskButtonStruct();
                    if (taskButtonStruct2 == null || (lotterySchema = taskButtonStruct2.getSchema()) == null) {
                        lotterySchema = commerceChallengeTask.getLotterySchema();
                    }
                    DmtTextView dmtTextView6 = commerceFlyBoxDelegate2.LIZ;
                    if (dmtTextView6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS6S1300000_22(commerceFlyBoxDelegate2, commerceChallengeTask, challenge, lotterySchema, 1));
                    }
                }
                if (commerceChallengeTask.getHasLotteryGift()) {
                    if (commerceFlyBoxDelegate2.LIZIZ == null) {
                        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
                        if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
                            if (view3 != null) {
                                context = view3.getContext();
                            } else {
                                context = null;
                            }
                            flyBoxFloatViewLJ = iCommerceNationalTaskServiceLJJIIJZLJL.LJ(context, commerceChallengeTask.getLotterySmallLogo(), commerceChallengeTask.getLotteryLogo());
                        } else {
                            flyBoxFloatViewLJ = null;
                        }
                        commerceFlyBoxDelegate2.LIZIZ = flyBoxFloatViewLJ;
                        if (flyBoxFloatViewLJ != null) {
                            flyBoxFloatViewLJ.setJumpToLandPageListener(new ALambdaS912S0100000_28(commerceChallengeTask, 53));
                        }
                    }
                    InterfaceC1328910kZq interfaceC1328910kZq = commerceFlyBoxDelegate2.LIZIZ;
                    if (interfaceC1328910kZq != null && (view2 = interfaceC1328910kZq.getView()) != null) {
                        if (view2.getParent() != null && (view3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view3) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view2);
                        }
                        view2.setVisibility(0);
                        if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                            layoutParams.addRule(12);
                            layoutParams.addRule(21);
                            layoutParams.bottomMargin = (int) UIUtils.dip2Px(view2.getContext(), 118.0f);
                            viewGroup.addView(view2, layoutParams);
                        }
                    }
                }
                String lotteryReportSchema = commerceChallengeTask.getLotteryReportSchema();
                if (lotteryReportSchema != null) {
                    ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL2 = NationalTaskServiceImpl.LJJIIJZLJL();
                    if (view3 != null) {
                        context2 = view3.getContext();
                    }
                    boolean z = context2 instanceof FragmentActivity;
                    challenge.getCid();
                    iCommerceNationalTaskServiceLJJIIJZLJL2.LJJIIJ(lotteryReportSchema);
                    return;
                }
                return;
            }
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cfq)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            InterfaceC1328910kZq interfaceC1328910kZq2 = commerceFlyBoxDelegate2.LIZIZ;
            if (interfaceC1328910kZq2 == null || (view = interfaceC1328910kZq2.getView()) == null) {
                return;
            }
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJFF(ViewStub viewStub) {
        this.LIZLLL = viewStub;
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJI(View view) {
        this.LIZ = view;
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJIIIZ(CheckableImageView checkableImageView) {
        this.LIZIZ = checkableImageView;
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJIILIIL(DmtTextView dmtTextView) {
        this.LIZJ = dmtTextView;
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJIILLIIL(ViewStub viewStub) {
        this.LJIL = viewStub;
    }

    @Override // X.InterfaceC1330150kbq
    public final void LIZJ(ViewStub viewStub) {
        this.LJIILIIL = viewStub;
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d0627);
        }
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJII(ViewStub viewStub) {
        this.LJI = viewStub;
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d063b);
        }
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJIIJ(C05FI c05fi) {
        this.LJIILL = c05fi;
        CommerceCheckboxLayout commerceCheckboxLayout = this.LJIILJJIL;
        if (commerceCheckboxLayout != null) {
            commerceCheckboxLayout.setCheckedListener(c05fi);
        }
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJIIJJI(ViewStub viewStub) {
        this.LJIIIZ = viewStub;
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d0625);
        }
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJ(float f) {
        boolean z;
        DmtTextView dmtTextView = this.LJIIJJI;
        if (dmtTextView != null) {
            if (f <= 0.9d) {
                z = true;
            } else {
                z = false;
            }
            dmtTextView.setClickable(z);
        }
    }

    public final void LJIJI(String str) {
        String cid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Challenge challenge = this.LJIJJ;
        if (challenge != null) {
            cid = challenge.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_id", cid);
        eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceHeaderDelegate", "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceHeaderDelegate", "sendBannerEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIJJ(String str) {
        String uid;
        User author;
        String cid;
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        String cid2 = null;
        if (iAppLogDepend != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Challenge challenge = this.LJIJJ;
            if (challenge != null) {
                cid = challenge.getCid();
            } else {
                cid = null;
            }
            EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
            eventJsonBuilder.addValuePair("link_type", "web_link");
            iAppLogDepend.onEventV1(applicationContext, str, "umeng", "challenge", cid, 0L, eventJsonBuilder.build());
        }
        Challenge challenge2 = this.LJIJJ;
        if (challenge2 != null && (author = challenge2.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Challenge challenge3 = this.LJIJJ;
        if (challenge3 != null) {
            cid2 = challenge3.getCid();
        }
        eventMapBuilderNewBuilder.appendParam("tag_id", cid2);
        eventMapBuilderNewBuilder.appendParam("link_type", "web_link");
        eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceHeaderDelegate", "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceHeaderDelegate", "sendLinkEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJIILL(ViewStub viewStub) {
        String absolutePath;
        C1328810kZg c1328810kZg = this.LJIJJLI;
        if (c1328810kZg != null) {
            Context context = this.LJIILLIIL;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            c1328810kZg.LIZ = context;
            c1328810kZg.LIZIZ = viewStub;
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d063c);
            }
            Context context3 = c1328810kZg.LIZ;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context3 = null;
            }
            float screenWidth = UIUtils.getScreenWidth(context3);
            Context context4 = c1328810kZg.LIZ;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context4 = null;
            }
            double dDip2Px = screenWidth - UIUtils.dip2Px(context4, 32.0f);
            c1328810kZg.LJIIIIZZ = (int) (0.39941690962099125d * dDip2Px);
            c1328810kZg.LJIIIZ = (int) (0.8746355685131195d * dDip2Px);
            c1328810kZg.LJIIJ = (int) (dDip2Px * 0.09329446064139942d);
            Context context5 = c1328810kZg.LIZ;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context5 = null;
            }
            c1328810kZg.LJIILL = (int) UIUtils.dip2Px(context5, 16.0f);
            try {
                Context context6 = c1328810kZg.LIZ;
                if (context6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context6 = null;
                }
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context6);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) == null) {
                    Context context7 = c1328810kZg.LIZ;
                    if (context7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    } else {
                        context2 = context7;
                    }
                    absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context2).getAbsolutePath();
                }
                new StringBuilder();
                c1328810kZg.LJIIZILJ = O.C(absolutePath, "/commerce3dCache/");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ban.com53", "insapat", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1330150kbq
    public final void LJIILJJIL(FrameLayout root, View parent, C776950UTa headerParam) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(headerParam, "headerParam");
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJIILLIIL = context;
        this.LJIIZILJ = root;
        this.LJIJ = parent;
        this.LJIJI = headerParam;
        this.LJIJJLI = new C1328810kZg();
    }
}
