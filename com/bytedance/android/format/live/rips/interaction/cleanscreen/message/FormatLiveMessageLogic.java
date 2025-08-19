package com.bytedance.android.format.live.rips.interaction.cleanscreen.message;

import X.C19900912my;
import X.C1E1A;
import X.C20548915Me;
import X.C567050M5s;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.format.live.rips.api.IFormatLivePromotionCardApi;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public final class FormatLiveMessageLogic extends BasicRipsLogic<C20548915Me> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final MutableLiveData<Pair<Integer, Integer>> chatMsgQueryAndAnswerCountPair;
    public final ReadOnlyProperty livePromotionCardApi$delegate;

    public final MutableLiveData<Pair<Integer, Integer>> getChatMsgQueryAndAnswerCountPair() {
        return this.chatMsgQueryAndAnswerCountPair;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        registerPromotionCardVisibility();
    }

    private final IFormatLivePromotionCardApi getLivePromotionCardApi() {
        return (IFormatLivePromotionCardApi) this.livePromotionCardApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveMessageLogic.class, "livePromotionCardApi", "getLivePromotionCardApi()Lcom/bytedance/android/format/live/rips/api/IFormatLivePromotionCardApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void registerPromotionCardVisibility() {
        LiveData<C19900912my> promotionCardStatus;
        IFormatLivePromotionCardApi livePromotionCardApi = getLivePromotionCardApi();
        if (livePromotionCardApi != null && (promotionCardStatus = livePromotionCardApi.getPromotionCardStatus()) != null) {
            promotionCardStatus.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C567050M5s(new ALambdaS926S0100000_42(this, 1)));
        }
    }

    public final void showMessage(C1E1A c1e1a) {
        if (c1e1a == null) {
            return;
        }
        postState(new ALambdaS926S0100000_42(c1e1a, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveMessageLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.livePromotionCardApi$delegate = getInjectionAware().LJI(this, IFormatLivePromotionCardApi.class, null);
        this.chatMsgQueryAndAnswerCountPair = new MutableLiveData<>(new Pair(0, 0));
    }
}
