package X;

import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedbackItem;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedbackSceneInfo;
import com.ss.android.ugc.aweme.ad.feed.lynx.LightFeedbackListModel;
import com.ss.android.ugc.aweme.ad.feed.lynx.api.LightFeedbackApi;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.197t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215306197t extends FeedBaseAdLightFeedbackComponent {
    public long W;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FeedBottomLightFeedBackBarNative;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent
    public final void LJJLJLI() {
        FeedbackSceneInfo feedbackSceneInfo = this.I;
        if (feedbackSceneInfo != null) {
            LJJZ(feedbackSceneInfo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215306197t(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    public final void LJJZZIII(boolean z) {
        Context context;
        FrameLayout frameLayoutLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (frameLayoutLJJLIIIJJIZ != null && (context = frameLayoutLJJLIIIJJIZ.getContext()) != null) {
            if (z) {
                DmtToast.makePositiveToast(context, R.string.__res_0x7f110284).show();
            } else {
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f110282).show();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent
    public final void LJJLIIIJLJLI(FrameLayout container, FeedbackSceneInfo feedbackSceneInfo) throws Throwable {
        List<FeedbackItem> feedbackList;
        List<FeedbackItem> feedbackList2;
        Object next;
        Intrinsics.checkNotNullParameter(container, "container");
        if (feedbackSceneInfo == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d1ec9, container, true);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0__res_0x7f0a0495);
        Object obj = null;
        if (textView != null && (feedbackList2 = feedbackSceneInfo.getFeedbackList()) != null) {
            Iterator<T> it = feedbackList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((FeedbackItem) next).isPositive() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FeedbackItem feedbackItem = (FeedbackItem) next;
            if (feedbackItem != null) {
                textView.setText(feedbackItem.getName());
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS267S0300000_44(this, feedbackItem, feedbackSceneInfo, 4));
            }
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._09_res_0x7f0a0494);
        if (textView2 != null && (feedbackList = feedbackSceneInfo.getFeedbackList()) != null) {
            Iterator<T> it2 = feedbackList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((FeedbackItem) next2).isPositive() == 0) {
                    obj = next2;
                    break;
                }
            }
            FeedbackItem feedbackItem2 = (FeedbackItem) obj;
            if (feedbackItem2 != null) {
                textView2.setText(feedbackItem2.getName());
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView2, new ALambdaS267S0300000_44(this, feedbackItem2, feedbackSceneInfo, 5));
            }
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0__res_0x7f0a0496);
        if (textView3 != null) {
            if (UIUtils.getScreenWidth(container.getContext()) <= UIUtils.dip2Px(container.getContext(), 320.0f)) {
                textView3.setText(R.string.__res_0x7f110286);
                return;
            }
            String feedbackTitle = feedbackSceneInfo.getFeedbackTitle();
            if (feedbackTitle == null) {
                return;
            }
            textView3.setText(feedbackTitle);
        }
    }

    public final void LJJZZI(FeedbackItem item, FeedbackSceneInfo feedbackSceneInfo) {
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        Intrinsics.checkNotNullParameter(item, "item");
        if (System.currentTimeMillis() - this.W < 1000) {
            return;
        }
        this.W = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("interact_type", 1);
        String name = item.getName();
        if (name != null) {
            linkedHashMap.put("dislike_name", name);
        }
        String id = item.getId();
        if (id != null) {
            linkedHashMap.put("dislike_id", id);
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
            linkedHashMap.put("creative_id", Long.valueOf(creativeId.longValue()));
        }
        Map<Integer, String> map = FeedBaseAdLightFeedbackComponent.V;
        if (feedbackSceneInfo != null) {
            numValueOf = Integer.valueOf(feedbackSceneInfo.getScene());
        } else {
            numValueOf = null;
        }
        String str = map.get(numValueOf);
        if (str != null) {
            linkedHashMap.put("enter_method", str);
        }
        final ALambdaS267S0300000_44 aLambdaS267S0300000_44 = new ALambdaS267S0300000_44(this, item, feedbackSceneInfo, 6);
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (logExtra = awemeRawAdLIZIZ.getLogExtra()) != null) {
            linkedHashMap.put("log_extra", logExtra);
        }
        Disposable disposable = this.E;
        if (disposable != null) {
            disposable.dispose();
        }
        Object value = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.E = ((LightFeedbackApi) value).postAdDislike(linkedHashMap, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent$doFetch$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                aLambdaS267S0300000_44.invoke(Integer.valueOf(baseResponse.error_code));
                return Unit.INSTANCE;
            }
        }, 16), new AConsumerS131S0100000_44((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent$doFetch$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                aLambdaS267S0300000_44.invoke(-1);
                return Unit.INSTANCE;
            }
        }, 16));
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent
    public final void LJJLIIIJL(AdLynxContainerModel lynxLightFeedbackModel, Fragment fragment) {
        Object objCreateFailure;
        List<FeedbackSceneInfo> lightFeedbackList;
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        Intrinsics.checkNotNullParameter(lynxLightFeedbackModel, "lynxLightFeedbackModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            objCreateFailure = (LightFeedbackListModel) GsonProvider.CC.get().getGson().fromJson(lynxLightFeedbackModel.getLynxRawData(), LightFeedbackListModel.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.ly.fee269", "insce", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        LightFeedbackListModel lightFeedbackListModel = (LightFeedbackListModel) objCreateFailure;
        if (lightFeedbackListModel != null && (lightFeedbackList = lightFeedbackListModel.getLightFeedbackList()) != null && !lightFeedbackList.isEmpty()) {
            this.G = true;
            C194A c194a = this.Q;
            if (c194a != null && (qArchLiveData2 = c194a.a) != null) {
                qArchLiveData2.observe(fragment, this.T);
            }
            C951700alR c951700alR = this.R;
            if (c951700alR != null && (qArchLiveData = c951700alR.c) != null) {
                qArchLiveData.observe(fragment, this.U);
            }
            for (FeedbackSceneInfo feedbackSceneInfo : lightFeedbackListModel.getLightFeedbackList()) {
                int scene = feedbackSceneInfo.getScene();
                List<FeedbackItem> feedbackList = feedbackSceneInfo.getFeedbackList();
                if (((LinkedHashMap) this.H).get(Integer.valueOf(scene)) == null && feedbackList != null && feedbackList.size() >= 2) {
                    Map<Integer, String[]> map = this.H;
                    Integer numValueOf = Integer.valueOf(scene);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(feedbackList.get(0).getId());
                    sb.append(',');
                    sb.append(feedbackList.get(1).getId());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(feedbackList.get(0).getName());
                    sb2.append(',');
                    sb2.append(feedbackList.get(1).getName());
                    map.put(numValueOf, new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2)});
                }
                if (scene != -1 && scene != 1 && scene != 2) {
                    if (scene != 3) {
                        if (scene != 4) {
                        }
                    } else {
                        this.f8491J = feedbackSceneInfo;
                        this.I = feedbackSceneInfo;
                    }
                }
                LJJZ(feedbackSceneInfo);
                this.I = feedbackSceneInfo;
            }
        }
    }
}
