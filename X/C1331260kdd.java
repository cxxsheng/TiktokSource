package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.ACallableS0S2000000_9;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.duet.DuetDetailArguments;
import com.ss.android.ugc.aweme.duet.DuetDetailListArguments;
import com.ss.android.ugc.aweme.duet.DuetDetailListProvider;
import com.ss.android.ugc.aweme.duet.model.DuetDetailResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.i18n.NumberFormatWithSpace;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.DuetMobEventConfig;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.trends.ab.TrendsLargeFontAdaptAB;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331260kdd extends BaseDetailFragment implements InterfaceC432930GrY {
    public static final /* synthetic */ int j = 0;
    public C432920GrX c;
    public DuetDetailArguments d;
    public C1510705p0 e;
    public DmtStatusView f;
    public LinearLayout g;
    public C1326240kVX h;

    @Override // X.AbstractC1330750kco
    public final String getCurId() {
        return "";
    }

    @Override // X.AbstractC1330750kco
    public final String getLabelName(int i) {
        return "";
    }

    @Override // X.AbstractC1330750kco
    public final int getResId() {
        return R.layout.__res_0x7f0d1065;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/duet/DuetDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DuetDetailFragment";
    }

    @Override // X.AbstractC1330750kco
    public final String getShootWayLabel() {
        return "";
    }

    @Override // X.AbstractC1330750kco
    public final boolean mobStayTimeOnPause() {
        return false;
    }

    @Override // X.InterfaceC432930GrY
    public final void FQ0() {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.f) != null) {
            dmtStatusView.showError(true);
        }
    }

    @Override // X.AbstractC1330750kco
    public final FragmentPagerAdapter getFragmentPagerAdapter() {
        final FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final List<AmeBaseFragment> listWV = wV();
        return new FragmentPagerAdapter(childFragmentManager, listWV) { // from class: X.0B9Z
            public final List<Fragment> a;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.a.get(i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(childFragmentManager);
                Intrinsics.checkNotNullParameter(childFragmentManager, "fragmentManager");
                Intrinsics.checkNotNullParameter(listWV, "fragmentList");
                this.a = listWV;
            }
        };
    }

    public final List<AmeBaseFragment> wV() {
        String originAwemeId;
        String duetGroupId;
        Integer duration;
        int iIntValue;
        DuetDetailArguments duetDetailArguments = this.d;
        String originDuetResourceUri = null;
        if (duetDetailArguments != null) {
            originAwemeId = duetDetailArguments.getOriginAwemeId();
        } else {
            originAwemeId = null;
        }
        DuetDetailArguments duetDetailArguments2 = this.d;
        if (duetDetailArguments2 != null) {
            duetGroupId = duetDetailArguments2.getDuetGroupId();
        } else {
            duetGroupId = null;
        }
        DuetDetailArguments duetDetailArguments3 = this.d;
        if (duetDetailArguments3 != null) {
            duration = duetDetailArguments3.getDuration();
        } else {
            duration = null;
        }
        DuetDetailArguments duetDetailArguments4 = this.d;
        if (duetDetailArguments4 != null) {
            originDuetResourceUri = duetDetailArguments4.getOriginDuetResourceUri();
        }
        DuetDetailListArguments duetDetailListArguments = new DuetDetailListArguments(originAwemeId, "duet_page", duetGroupId, duration, originDuetResourceUri);
        C1331320kdj c1331320kdj = new C1331320kdj();
        Bundle bundle = new Bundle();
        bundle.putInt("detail_aweme_list_type", 25);
        bundle.putString("event_label", "duet_page");
        bundle.putString("detail_id", duetDetailListArguments.getOriginAwemeId());
        bundle.putString("enter_from", duetDetailListArguments.getEnterFrom());
        bundle.putString("process_id", UUID.randomUUID().toString());
        bundle.putString("duet_group_id", duetDetailListArguments.getDuetGroupId());
        Integer duetVideoDuration = duetDetailListArguments.getDuetVideoDuration();
        boolean z = false;
        if (duetVideoDuration != null) {
            iIntValue = duetVideoDuration.intValue();
        } else {
            iIntValue = 0;
        }
        bundle.putInt("duet_video_duration", iIntValue);
        bundle.putString("origin_duet_resource_uri", duetDetailListArguments.getOriginDuetResourceUri());
        c1331320kdj.setArguments(bundle);
        c1331320kdj.M = new DuetDetailListProvider(duetDetailListArguments.getOriginAwemeId());
        if (this.mCurPos == 0) {
            z = true;
        }
        c1331320kdj.D = z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c1331320kdj);
        this.mFragments = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC1330760kcp interfaceC1330760kcp : this.mFragments) {
            Intrinsics.checkNotNull(interfaceC1330760kcp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment");
            arrayList2.add(interfaceC1330760kcp);
        }
        return arrayList2;
    }

    @Override // X.AbstractC1330750kco
    public final InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1333890khs(viewGroup, Boolean.FALSE);
    }

    @Override // X.AbstractC1330750kco
    public final void initArguments(Bundle bundle) {
        Serializable serializable;
        DuetDetailArguments duetDetailArguments = null;
        if (bundle != null) {
            serializable = bundle.getSerializable("argument_duet_page");
        } else {
            serializable = null;
        }
        if (serializable instanceof DuetDetailArguments) {
            duetDetailArguments = (DuetDetailArguments) serializable;
        }
        this.d = duetDetailArguments;
    }

    public final void xV(boolean z) {
        Boolean boolValueOf;
        List<InterfaceC1330760kcp> list;
        String originAwemeId;
        DmtStatusView dmtStatusView = this.f;
        String enterFrom = null;
        if (dmtStatusView != null) {
            boolValueOf = Boolean.valueOf(dmtStatusView.showOnRefresh(true));
        } else {
            boolValueOf = null;
        }
        if (!C0G0D.LIZLLL(boolValueOf)) {
            return;
        }
        C432920GrX c432920GrX = this.c;
        if (c432920GrX != null) {
            Object[] objArr = new Object[2];
            DuetDetailArguments duetDetailArguments = this.d;
            if (duetDetailArguments != null) {
                originAwemeId = duetDetailArguments.getOriginAwemeId();
            } else {
                originAwemeId = null;
            }
            objArr[0] = originAwemeId;
            DuetDetailArguments duetDetailArguments2 = this.d;
            if (duetDetailArguments2 != null) {
                enterFrom = duetDetailArguments2.getEnterFrom();
            }
            objArr[1] = enterFrom;
            c432920GrX.sendRequest(objArr);
        }
        if (z && (list = this.mFragments) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1330760kcp) it.next()).refresh();
            }
        }
    }

    @Override // X.InterfaceC432930GrY
    public final void mN(C1326240kVX c1326240kVX) {
        User author;
        Aweme awemeLIZ;
        UrlModel optimizedCover;
        UrlModel cover;
        UrlModel optimizedCover2;
        String nickname;
        String nickname2;
        if (c1326240kVX != null) {
            DmtStatusView dmtStatusView = this.f;
            if (dmtStatusView != null) {
                dmtStatusView.reset(true);
            }
            this.h = c1326240kVX;
            C1510705p0 c1510705p0 = this.e;
            String string = null;
            if (c1510705p0 != null && (awemeLIZ = c1326240kVX.LIZ()) != null) {
                DmtTextView dmtTextView = c1510705p0.LJ;
                if (dmtTextView != null) {
                    Context context = c1510705p0.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Object[] objArr = new Object[1];
                    User author2 = awemeLIZ.getAuthor();
                    if (author2 != null) {
                        nickname2 = author2.getNickname();
                    } else {
                        nickname2 = null;
                    }
                    objArr[0] = nickname2;
                    dmtTextView.setText(context.getString(R.string.__res_0x7f112db8, objArr));
                }
                DmtTextView dmtTextView2 = c1510705p0.LJFF;
                if (dmtTextView2 != null) {
                    User author3 = awemeLIZ.getAuthor();
                    if (author3 != null) {
                        nickname = author3.getNickname();
                    } else {
                        nickname = null;
                    }
                    dmtTextView2.setText(nickname);
                }
                DmtTextView dmtTextView3 = c1510705p0.LJI;
                if (dmtTextView3 != null) {
                    Context context2 = c1510705p0.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    dmtTextView3.setText(context2.getString(R.string.__res_0x7f1123ea, NumberFormatWithSpace.getDisplayCount2(c1326240kVX.LIZIZ())));
                }
                Video video = awemeLIZ.getVideo();
                if (video != null) {
                    optimizedCover = video.getOptimizedCover();
                } else {
                    optimizedCover = null;
                }
                if (C2070707x8.LIZ(optimizedCover)) {
                    SmartImageView smartImageView = c1510705p0.LIZLLL;
                    Video video2 = awemeLIZ.getVideo();
                    if (video2 != null) {
                        optimizedCover2 = video2.getOptimizedCover();
                    } else {
                        optimizedCover2 = null;
                    }
                    FrescoHelper.LIZJ(smartImageView, optimizedCover2);
                } else {
                    SmartImageView smartImageView2 = c1510705p0.LIZLLL;
                    Video video3 = awemeLIZ.getVideo();
                    if (video3 != null) {
                        cover = video3.getCover();
                    } else {
                        cover = null;
                    }
                    FrescoHelper.LIZJ(smartImageView2, cover);
                }
            }
            TextView textView = this.mTitle;
            if (textView != null) {
                Context context3 = getContext();
                if (context3 != null) {
                    Object[] objArr2 = new Object[1];
                    Aweme awemeLIZ2 = c1326240kVX.LIZ();
                    if (awemeLIZ2 != null && (author = awemeLIZ2.getAuthor()) != null) {
                        string = author.getNickname();
                    }
                    objArr2[0] = string;
                    string = context3.getString(R.string.__res_0x7f112db8, objArr2);
                }
                textView.setText(string);
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView2 = this.f;
        if (dmtStatusView2 == null) {
            return;
        }
        dmtStatusView2.showError(true);
    }

    @Override // X.AbstractC1330750kco, X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        int iLJI;
        Integer numValueOf;
        super.onScroll(i, i2);
        C1510705p0 c1510705p0 = this.e;
        Float fValueOf = null;
        int bottom = 0;
        if (c1510705p0 != null) {
            FrameLayout frameLayout = c1510705p0.LIZJ;
            if (frameLayout != null) {
                numValueOf = Integer.valueOf(frameLayout.getBottom());
            } else {
                numValueOf = null;
            }
            iLJI = C0G0D.LJI(numValueOf);
        } else {
            iLJI = 0;
        }
        View view = this.mTitleColorCtrl;
        if (view != null) {
            bottom = view.getBottom();
        }
        int i3 = iLJI - bottom;
        float f = i / i3;
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        View view2 = this.mTitleColorCtrl;
        if (view2 != null) {
            view2.setAlpha(f);
        }
        TextView textView = this.mTitle;
        if (textView != null) {
            textView.setAlpha(f * f * f);
        }
        C1510705p0 c1510705p02 = this.e;
        if (c1510705p02 != null) {
            float fPow = (float) Math.pow(1 - (i / i3), 3.0d);
            FrameLayout frameLayout2 = c1510705p02.LIZJ;
            if (frameLayout2 != null) {
                frameLayout2.setAlpha(fPow);
            }
        }
        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DuetDetailFragment.kt onScroll], tools detail, 标题alpha=");
        TextView textView2 = this.mTitle;
        if (textView2 != null) {
            fValueOf = Float.valueOf(textView2.getAlpha());
        }
        sb.append(fValueOf);
        sb.append(", translationY=");
        sb.append(i);
        sb.append(", maxScrollDistance=");
        sb.append(i3);
        ToolsLogUtil.d(c423330Gc4, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [X.0GrX, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String awemeId;
        String awemeId2;
        String enterFrom;
        Object objCreateFailure;
        String enterFrom2;
        View view2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String duetEnterType;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d1041, viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iyh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = new C1510705p0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS859S0100000_28(this, 220));
        this.f = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 1936));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 1935));
        }
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS65S0100000_28(this, 29));
        }
        DuetDetailArguments duetDetailArguments = this.d;
        if (duetDetailArguments == null || (awemeId = duetDetailArguments.getOriginAwemeId()) == null) {
            DuetDetailArguments duetDetailArguments2 = this.d;
            if (duetDetailArguments2 != null) {
                awemeId = duetDetailArguments2.getAwemeId();
            } else {
                awemeId = null;
            }
        }
        DuetDetailArguments duetDetailArguments3 = this.d;
        if (duetDetailArguments3 != null) {
            awemeId2 = duetDetailArguments3.getAwemeId();
        } else {
            awemeId2 = null;
        }
        DuetDetailArguments duetDetailArguments4 = this.d;
        if (duetDetailArguments4 != null) {
            enterFrom = duetDetailArguments4.getEnterFrom();
        } else {
            enterFrom = null;
        }
        try {
            DuetDetailArguments duetDetailArguments5 = this.d;
            if (duetDetailArguments5 != null && (duetEnterType = duetDetailArguments5.getDuetEnterType()) != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(duetEnterType));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.due.due17", "inact5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String enterMethod = null;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).duetAndDuetSingService().mobEvent(new DuetMobEventConfig("duet_entrance_show", awemeId, awemeId2, 0, "click_anchor", enterFrom, null, null, null, null, "duet", null, (Integer) objCreateFailure));
        ?? r4 = new C2244551CmQ<C0G80<DuetDetailResponse>, InterfaceC432930GrY>() { // from class: X.0GrX
            {
                bindModel(new C0G80<DuetDetailResponse>() { // from class: X.0FwE
                    @Override // X.C0G80
                    public final boolean checkParams(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (params.length >= 2) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.C0G80
                    public final boolean sendRequest(Object... params) {
                        String str;
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
                            return false;
                        }
                        Object[] objArrCopyOf = Arrays.copyOf(params, params.length);
                        Object obj = objArrCopyOf[0];
                        String str2 = null;
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        Object obj2 = objArrCopyOf[1];
                        if (obj2 instanceof String) {
                            str2 = (String) obj2;
                        }
                        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S2000000_9(str, str2, 2), 0);
                        return true;
                    }
                });
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                DuetDetailResponse duetDetailResponse;
                InterfaceC432930GrY interfaceC432930GrY = (InterfaceC432930GrY) this.mView;
                if (interfaceC432930GrY != null) {
                    T t2 = this.mModel;
                    if (t2 != 0) {
                        duetDetailResponse = (DuetDetailResponse) t2.getData();
                        if (duetDetailResponse != null && duetDetailResponse.status_code == 0) {
                            interfaceC432930GrY.mN(duetDetailResponse.LJJLIIIJLJLI());
                            return;
                        }
                    } else {
                        duetDetailResponse = null;
                    }
                    new Exception(String.valueOf(duetDetailResponse));
                    interfaceC432930GrY.FQ0();
                }
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                InterfaceC432930GrY interfaceC432930GrY = (InterfaceC432930GrY) this.mView;
                if (interfaceC432930GrY != null) {
                    interfaceC432930GrY.FQ0();
                }
            }
        };
        this.c = r4;
        r4.LJJ(this);
        xV(false);
        DuetDetailArguments duetDetailArguments6 = this.d;
        if (duetDetailArguments6 != null) {
            enterMethod = duetDetailArguments6.getEnterMethod();
        }
        DuetDetailArguments duetDetailArguments7 = this.d;
        if (duetDetailArguments7 != null) {
            enterFrom2 = duetDetailArguments7.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_half_screen", 0);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("duet_detail_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.duet.DuetDetailMobHelper", "com.ss.android.ugc.aweme.duet.DuetDetailMobHelper", "mobDuetDetailPageShow", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
        if (TrendsLargeFontAdaptAB.LIZ()) {
            LinearLayout linearLayout2 = this.g;
            if (linearLayout2 != null) {
                view2 = null;
                ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 144, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, linearLayout2);
                linearLayout2.setPadding(0, linearLayout2.getPaddingTop(), 0, linearLayout2.getPaddingBottom());
            } else {
                view2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy9);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null) {
                    boolValueOf2 = Boolean.valueOf(iLargeFontModeServiceLIZ.isLargeFontMode());
                } else {
                    boolValueOf2 = view2;
                }
                if (C0G0D.LIZLLL(boolValueOf2)) {
                    float f = 23;
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vpt);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof TextView)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = view2;
            }
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            if (textView != null) {
                ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView);
                textView.setTextSize(15.0f);
            }
            ILargeFontModeService iLargeFontModeServiceLIZ2 = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ2 != null) {
                boolValueOf = Boolean.valueOf(iLargeFontModeServiceLIZ2.isLargeFontMode());
            } else {
                boolValueOf = view2;
            }
            if (C0G0D.LIZLLL(boolValueOf)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
                if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof View)) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = view2;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    float f2 = 48;
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1q);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                    float f3 = 48;
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                }
            }
            TextView textView2 = this.mTitle;
            if (textView2 != null) {
                textView2.setTextSize(17.0f);
            }
        }
    }
}
