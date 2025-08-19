package com.bytedance.android.format.live.rips.interaction.cleanscreen.input;

import X.C0P9F;
import X.C0UU9;
import X.C1E1A;
import X.C2277791Dyw;
import X.C2277931DzA;
import X.InterfaceC1162304Zu;
import android.text.SpannableString;
import com.bytedance.android.format.live.rips.api.IFormatLiveInputApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveInputLogic extends BasicRipsLogic<C0UU9> implements IFormatLiveInputApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277791Dyw Companion;
    public final ReadOnlyProperty liveMessageApi$delegate;
    public final ReadOnlyProperty liveMessageServiceLogic$delegate;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public int[] mPromotionCardAnchorLocation;

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveInputApi
    public int[] getPromotionCardAnchorLocation() {
        return this.mPromotionCardAnchorLocation;
    }

    private final IFormatLiveMessageApi getLiveMessageApi() {
        return (IFormatLiveMessageApi) this.liveMessageApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final FormatLiveMessageServiceLogic getLiveMessageServiceLogic() {
        return (FormatLiveMessageServiceLogic) this.liveMessageServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Dyw] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveInputLogic.class, "liveMessageApi", "getLiveMessageApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveMessageApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveInputLogic.class, "liveMessageServiceLogic", "getLiveMessageServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveMessageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveInputLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.1Dyw
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        C2277931DzA c2277931DzA;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C2277931DzA c2277931DzA2;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        super.onCreate();
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzA.Z.LIZ(c2277931DzA, C2277931DzA.L1[50])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
            if (liveServiceLogic2 != null && (c2277931DzA2 = liveServiceLogic2.c) != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c2277931DzA2.Z.LIZ(c2277931DzA2, C2277931DzA.L1[50])) != null) {
                interfaceC1162304Zu2.setValue(Boolean.FALSE);
            }
            postState(AFLambdaS408S0000000_49.get$arr$(11));
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveInputApi
    public void setPromotionCardAnchorLocation(int[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mPromotionCardAnchorLocation = value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveInputLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.liveMessageApi$delegate = getInjectionAware().LJI(this, IFormatLiveMessageApi.class, null);
        this.liveMessageServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveMessageServiceLogic.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.mPromotionCardAnchorLocation = new int[]{0, 0};
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveInputApi
    public void onMessageSendSuccess(C1E1A c1e1a) {
        SpannableString spannableString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessageSendSuccess ");
        if (c1e1a != null) {
            spannableString = c1e1a.LIZ;
        } else {
            spannableString = null;
        }
        sb.append((Object) spannableString);
        ALogger.i("FormatLiveInputLogic", StringBuilderCache.release(sb));
        IFormatLiveMessageApi liveMessageApi = getLiveMessageApi();
        if (liveMessageApi != null) {
            liveMessageApi.showMessage(c1e1a);
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveInputApi
    public void sendMessage(String content, C0P9F callBack) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user send message ");
        sb.append(content);
        ALogger.i("FormatLiveInputLogic", StringBuilderCache.release(sb));
        FormatLiveMessageServiceLogic liveMessageServiceLogic = getLiveMessageServiceLogic();
        if (liveMessageServiceLogic != null) {
            liveMessageServiceLogic.LJIL(content, "text", callBack);
        }
    }
}
