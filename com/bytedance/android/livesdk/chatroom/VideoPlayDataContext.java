package com.bytedance.android.livesdk.chatroom;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C636800Orb;
import X.C657040Pj9;
import X.C657050PjA;
import X.C657060PjB;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class VideoPlayDataContext extends C1627510sLS {
    public static final C657060PjB f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public static final Integer h;
    public final C951570alE b = C1606420rnR.LIZ(this, CollectionsKt__CollectionsKt.emptyList(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, 2, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE e = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<List<C636800Orb>> Zk1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, g[0]);
    }

    public final InterfaceC1162204Zt<Integer> al1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, g[1]);
    }

    public final InterfaceC1162704Zy<C636800Orb> bl1() {
        return (InterfaceC1162704Zy) this.d.LIZ(this, g[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VideoPlayDataContext.class, "playList", "getPlayList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VideoPlayDataContext.class, "playState", "getPlayState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VideoPlayDataContext.class, "videoPlaying", "getVideoPlaying()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(VideoPlayDataContext.class, "isMute", "isMute()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f = new C657060PjB();
        h = new SSettingKey<Integer>() { // from class: X.06Cf
        }.getValue();
    }

    public final void cl1(Context context) {
        boolean z;
        String str;
        C636800Orb value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openPickVideoPanel, context is null: ");
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.d("VideoPlay", StringBuilderCache.release(sb));
        if (context == null) {
            return;
        }
        List<C636800Orb> value2 = Zk1().getValue();
        if (value2 == null || value2.isEmpty() || (value = bl1().getValue()) == null || (str = value.LIZ) == null) {
            str = "";
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(Zk1().getValue(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS369S0000000_15.get$arr$(117), 30, null);
        f.getClass();
        C657040Pj9 c657040Pj9 = new SSettingKey<C657050PjA>() { // from class: X.0Pj9
            {
                new C657050PjA();
                new C657050PjA();
            }
        };
        String strLIZIZ = c657040Pj9.getValue().LIZIZ();
        String strLIZ = c657040Pj9.getValue().LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sslocal://webcast_lynxview?url=");
        sb2.append(C657060PjB.LIZ(strLIZIZ, str, strJoinToString$default));
        sb2.append("&type=popup&gravity=bottom&height=450&rate_height=450&radius=8&fallback_url=sslocal://webcast_webview?url=");
        sb2.append(C657060PjB.LIZ(strLIZ, str, strJoinToString$default));
        sb2.append("&type=popup&gravity=bottom&height=450&rate_height=450&radius=8");
        String strRelease = StringBuilderCache.release(sb2);
        ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
        if (iLiveActionHandlerActionHandler != null) {
            iLiveActionHandlerActionHandler.handle(context, strRelease);
        }
    }
}
