package com.bytedance.android.format.live.rips.servicelogic;

import X.C1297560jlH;
import X.C1E1A;
import X.C2277431DyM;
import X.C2278291Dzk;
import X.InterfaceC1728110uxi;
import X.InterfaceC2277241Dy3;
import android.text.SpannableString;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public final class FormatLiveExplainServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] k;
    public String c;
    public final ReadOnlyProperty d;
    public final ArrayList<InterfaceC2277241Dy3> e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final Lazy h;
    public final ReadOnlyProperty i;
    public String j;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        this.e.clear();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.c = string;
        EventBusWrapper.register(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveExplainServiceLogic.class, "liveMessageApi", "getLiveMessageApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveMessageApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveExplainServiceLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveExplainServiceLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveExplainServiceLogic.class, "formatRtcServiceLogic", "getFormatRtcServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveRtcServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void LJIILLIIL(InterfaceC2277241Dy3 interfaceC2277241Dy3) {
        if (interfaceC2277241Dy3 != null && !this.e.contains(interfaceC2277241Dy3)) {
            this.e.add(interfaceC2277241Dy3);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277431DyM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.c = string;
    }

    @Subscribe
    public final void onNetworkChanged(C1297560jlH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALogger.i("FormatLiveExplainServiceLogic", "receive NetworkChangeEvent");
        if (event.LIZ == 0) {
            LJIJ(this, "network is not available");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveExplainServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = "";
        this.d = getInjectionAware().LJI(this, IFormatLiveMessageApi.class, null);
        this.e = new ArrayList<>();
        this.f = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.g = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 54));
        this.i = getInjectionAware().LJI(this, FormatLiveRtcServiceLogic.class, null);
        this.j = "";
    }

    public final void LJIIZILJ(FormatLiveExplainEvent event) {
        FormatLiveExplainEvent.EventType eventType;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZJ && (eventType = event.LIZ) != FormatLiveExplainEvent.EventType.UNKNOWN) {
            FormatLiveExplainEvent.EventType eventType2 = FormatLiveExplainEvent.EventType.END;
            boolean z = true;
            if (eventType != eventType2 && event.LIZIZ.length() == 0) {
                return;
            }
            if (event.LIZ == FormatLiveExplainEvent.EventType.START) {
                this.j = event.LJ;
            }
            if (this.j.length() > 0 && event.LIZ == eventType2) {
                event.LIZ(this.j);
                this.j = "";
            }
            String str = event.LJ;
            if (str == null || str.length() == 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showMessage ");
            sb.append(event.LIZIZ);
            ALogger.i("FormatLiveExplainServiceLogic", StringBuilderCache.release(sb));
            IFormatLiveMessageApi iFormatLiveMessageApi = (IFormatLiveMessageApi) this.d.getValue(this, k[0]);
            if (iFormatLiveMessageApi == null) {
                return;
            }
            C1E1A c1e1a = new C1E1A();
            c1e1a.LIZ = new SpannableString(event.LIZIZ);
            c1e1a.LJ = false;
            c1e1a.LJI = false;
            c1e1a.LJIIJ = FormatLiveBaseMessage.MessageType.CHAT.getType();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.c);
            sb2.append(event.LJ);
            String strRelease = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            c1e1a.LJIIL = strRelease;
            c1e1a.LJIILIIL = true;
            c1e1a.LJIJI = event.LIZLLL;
            if (event.LIZ != eventType2) {
                z = false;
            }
            c1e1a.LJIILJJIL = z;
            iFormatLiveMessageApi.showMessage(c1e1a);
        }
    }

    public static void LJIJ(FormatLiveExplainServiceLogic formatLiveExplainServiceLogic, String reason) {
        C2278291Dzk c2278291Dzk;
        formatLiveExplainServiceLogic.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        FormatLiveRtcServiceLogic formatLiveRtcServiceLogic = (FormatLiveRtcServiceLogic) formatLiveExplainServiceLogic.i.getValue(formatLiveExplainServiceLogic, k[3]);
        if (formatLiveRtcServiceLogic != null && (c2278291Dzk = formatLiveRtcServiceLogic.e) != null) {
            c2278291Dzk.LIZJ(reason, true);
        }
    }
}
