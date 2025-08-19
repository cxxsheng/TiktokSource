package com.bytedance.android.format.live.rips.interaction.nocleanscreen.titleattached;

import X.C2277181Dxx;
import X.C2277931DzA;
import X.InterfaceC1162704Zy;
import android.content.Context;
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
public final class FormatLiveTitleAttachedLogic extends BasicRipsLogic<C2277181Dxx> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveTitleAttachedLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveTitleAttachedLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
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
    public FormatLiveTitleAttachedLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
    }
}
