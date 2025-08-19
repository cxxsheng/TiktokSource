package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329740kbB extends AbstractC1329820kbJ {
    public static final /* synthetic */ int g = 0;
    public View c;
    public SmartImageView d;
    public View e;
    public View f;

    @Override // X.AbstractC1329820kbJ
    public final void LIZIZ() {
    }

    @Override // X.AbstractC1329820kbJ
    public final void LJI() {
    }

    @Override // X.AbstractC1329820kbJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1329820kbJ
    public final void LIZ() {
        NextLiveData<Boolean> nextLiveDataAl1;
        String str;
        boolean z;
        boolean z2;
        NextLiveData<Boolean> nextLiveDataAl12;
        ViewGroup.LayoutParams layoutParams;
        NextLiveData<Boolean> nextLiveDataAl13;
        ViewGroup.LayoutParams layoutParams2;
        NextLiveData<Boolean> nextLiveDataAl14;
        ViewGroup.LayoutParams layoutParams3;
        SmartImageView smartImageView;
        List<String> urlList;
        Challenge challengeLIZJ = LIZJ();
        ChallengeDetailParam challengeDetailParamLIZLLL = LIZLLL();
        if (challengeLIZJ != null && challengeDetailParamLIZLLL != null) {
            View view = this.c;
            if (view != null) {
                view.setVisibility(0);
            }
            C1329730kbA c1329730kbA = new C1329730kbA(0);
            String challengeBgUrl = challengeLIZJ.getChallengeBgUrl();
            UrlModel backgroundImageUrl = challengeLIZJ.getBackgroundImageUrl();
            boolean z3 = true;
            if (challengeLIZJ.isCommerceAndValid()) {
                UrlModel challengeNewCoverPhoto = challengeLIZJ.getChallengeNewCoverPhoto();
                if (challengeNewCoverPhoto != null) {
                    urlList = challengeNewCoverPhoto.getUrlList();
                } else {
                    urlList = null;
                }
                if (!CollectionUtils.isEmpty(urlList)) {
                    c1329730kbA.LIZ = C2227308hI.LIZ(challengeLIZJ.getChallengeNewCoverPhoto());
                } else if (challengeLIZJ.getVerticalType() == 2 || challengeLIZJ.isVsChallenge() || challengeLIZJ.isVsChallenge()) {
                    c1329730kbA.LIZLLL = Integer.valueOf(R.drawable.__res_0x7f085f43);
                    c1329730kbA.LJ = ImageView.ScaleType.FIT_XY;
                }
            } else if (!TextUtils.isEmpty(challengeBgUrl)) {
                if (challengeBgUrl == null) {
                    str = "";
                } else {
                    str = challengeBgUrl;
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "gecko/resource", false, 2, (Object) null)) {
                    c1329730kbA.LIZJ = challengeBgUrl;
                } else {
                    c1329730kbA.LIZIZ = challengeBgUrl;
                }
            } else if (backgroundImageUrl != null) {
                c1329730kbA.LIZ = C2227308hI.LIZ(backgroundImageUrl);
            } else {
                User author = challengeLIZJ.getAuthor();
                if (author != null && challengeLIZJ.getSubType() == 1) {
                    c1329730kbA.LIZ = C2227308hI.LIZ(author.getAvatarLarger());
                }
            }
            C2226908hE c2226908hE = c1329730kbA.LIZ;
            if (c2226908hE != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                lightenImageRequestBuilderLoad.callerId("AbsCommonHeaderView");
                lightenImageRequestBuilderLoad.into(this.d);
                lightenImageRequestBuilderLoad.display();
                z = true;
            } else {
                z = false;
            }
            String str2 = c1329730kbA.LIZJ;
            if (str2 != null) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"/"}, false, 0, 6, (Object) null);
                String str3 = (String) listSplit$default.get(listSplit$default.size() - 1);
                ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
                TaskConfig taskConfig = new TaskConfig("");
                taskConfig.setChannel("fe_lynx_main_resource");
                taskConfig.setBundle(str3);
                taskConfig.setUseAssetsLoader(false);
                taskConfig.setUseCdnLoader(false);
                taskConfig.setDynamic(1);
                resourceLoaderServiceWith.loadAsync("", taskConfig, new ALambdaS912S0100000_28(this, 610), new ALambdaS153S1100000_28(str2, this, 21));
                z2 = true;
            } else {
                z2 = false;
            }
            String str4 = c1329730kbA.LIZIZ;
            if (str4 != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str4);
                lightenImageRequestBuilderLoad2.callerId("AbsCommonHeaderView");
                lightenImageRequestBuilderLoad2.into(this.d);
                lightenImageRequestBuilderLoad2.display();
                z = true;
            }
            Integer num = c1329730kbA.LIZLLL;
            if (num != null) {
                int iIntValue = num.intValue();
                SmartImageView smartImageView2 = this.d;
                if (smartImageView2 != null) {
                    smartImageView2.setImageResource(iIntValue);
                }
            } else {
                z3 = z;
            }
            ImageView.ScaleType scaleType = c1329730kbA.LJ;
            if (scaleType != null && (smartImageView = this.d) != null) {
                smartImageView.setScaleType(scaleType);
            }
            if (z3) {
                View view2 = this.c;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = this.e;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.f;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                View view5 = this.f;
                if (view5 != null && (layoutParams3 = view5.getLayoutParams()) != null) {
                    layoutParams3.height = C2213508f4.LIZIZ(CameraPositionSearchWaitTime.DEFAULT);
                    View view6 = this.f;
                    if (view6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams3);
                    }
                }
                SmartImageView smartImageView3 = this.d;
                if (smartImageView3 != null && (layoutParams2 = smartImageView3.getLayoutParams()) != null) {
                    layoutParams2.height = C2213508f4.LIZIZ(CameraPositionSearchWaitTime.DEFAULT);
                    SmartImageView smartImageView4 = this.d;
                    if (smartImageView4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView4, layoutParams2);
                    }
                    TopicDetailViewModel topicDetailViewModel = this.b;
                    if (topicDetailViewModel != null && (nextLiveDataAl14 = topicDetailViewModel.al1()) != null) {
                        nextLiveDataAl14.setValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z2) {
                SmartImageView smartImageView5 = this.d;
                if (smartImageView5 == null || (layoutParams = smartImageView5.getLayoutParams()) == null) {
                    return;
                }
                layoutParams.height = UnitUtils.dp2px(130.0d);
                SmartImageView smartImageView6 = this.d;
                if (smartImageView6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView6, layoutParams);
                }
                TopicDetailViewModel topicDetailViewModel2 = this.b;
                if (topicDetailViewModel2 == null || (nextLiveDataAl13 = topicDetailViewModel2.al1()) == null) {
                    return;
                }
                nextLiveDataAl13.setValue(Boolean.FALSE);
                return;
            }
            View view7 = this.c;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            TopicDetailViewModel topicDetailViewModel3 = this.b;
            if (topicDetailViewModel3 == null || (nextLiveDataAl12 = topicDetailViewModel3.al1()) == null) {
                return;
            }
            nextLiveDataAl12.setValue(Boolean.FALSE);
            return;
        }
        View view8 = this.c;
        if (view8 != null) {
            view8.setVisibility(8);
        }
        SmartImageView smartImageView7 = this.d;
        if (smartImageView7 != null) {
            smartImageView7.setVisibility(8);
        }
        TopicDetailViewModel topicDetailViewModel4 = this.b;
        if (topicDetailViewModel4 == null || (nextLiveDataAl1 = topicDetailViewModel4.al1()) == null) {
            return;
        }
        nextLiveDataAl1.setValue(Boolean.FALSE);
    }

    @Override // X.AbstractC1329820kbJ
    public final void LJFF(ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SmartImageView smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c_t_res_0x7f0a19cf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewGroup != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bk_);
        } else {
            smartImageView = null;
        }
        this.d = smartImageView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bxj);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bxk);
        }
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1329740kbB(ViewGroup viewGroup, FragmentActivity activity) {
        super(viewGroup, activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
