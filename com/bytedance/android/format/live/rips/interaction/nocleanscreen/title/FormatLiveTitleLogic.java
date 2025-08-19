package com.bytedance.android.format.live.rips.interaction.nocleanscreen.title;

import X.C2277221Dy1;
import X.C2277231Dy2;
import X.C2277931DzA;
import X.C777160UTv;
import X.InterfaceC1162704Zy;
import X.InterfaceC2277241Dy3;
import android.content.Context;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveExplainServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveTitleLogic extends BasicRipsLogic<C777160UTv> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277221Dy1 Companion;
    public C2277231Dy2 explainServiceListener;
    public final ReadOnlyProperty explainServiceLogic$delegate;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;

    private final FormatLiveExplainServiceLogic getExplainServiceLogic() {
        return (FormatLiveExplainServiceLogic) this.explainServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        FormatLiveExplainServiceLogic explainServiceLogic = getExplainServiceLogic();
        if (explainServiceLogic != null) {
            explainServiceLogic.LJIILLIIL(this.explainServiceListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        C2277231Dy2 c2277231Dy2;
        super.onDestroy();
        FormatLiveExplainServiceLogic explainServiceLogic = getExplainServiceLogic();
        if (explainServiceLogic != null && (c2277231Dy2 = this.explainServiceListener) != null) {
            explainServiceLogic.e.contains(c2277231Dy2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Dy1] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveTitleLogic.class, "explainServiceLogic", "getExplainServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveExplainServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveTitleLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveTitleLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.1Dy1
        };
    }

    public final void showProfileDialog() {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.AvatarInfo avatarInfo;
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
            long avatarUid = avatarInfo.getAvatarUid();
            if (avatarUid > 0) {
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                FormatUtil.LJIILIIL(String.valueOf(avatarUid), (Context) getInjectionAware().get(Context.class, null), true, null);
                FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
                if (logServiceLogic != null) {
                    logServiceLogic.LJIIZILJ("avatar_live_click_user", null);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Dy2] */
    public FormatLiveTitleLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.explainServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveExplainServiceLogic.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.explainServiceListener = new InterfaceC2277241Dy3() { // from class: X.1Dy2
        };
    }
}
