package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig;
import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.filter.LinkmicSceneData;
import com.bytedance.android.livesdk.log.model.ClickSourceLog;
import com.bytedance.android.livesdk.log.model.CompleteLog;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.GlobalLog;
import com.bytedance.android.livesdk.log.model.ILiveAdLog;
import com.bytedance.android.livesdk.log.model.LinkCrossRoomLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdk.log.model.SendGiftResultLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359301HGz implements ILiveLoggerFilterConfig {
    public final Map<Class<?>, ILiveLogFilter<?>> a = new ConcurrentHashMap();
    public final Map<Class<?>, ILiveLogFilter<?>> b = new ConcurrentHashMap();
    public final Map<Object, InterfaceC2359281HGx> c = new ConcurrentHashMap();

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public final Map<Class<?>, ILiveLogFilter<?>> getMap() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public final Map<Object, InterfaceC2359281HGx> getSendLogFilter() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public final Map<Class<?>, ILiveLogFilter<?>> getFakeTempMap() {
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            return this.b;
        }
        return new ConcurrentHashMap();
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public final void initConfig() {
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            if (!((ConcurrentHashMap) this.b).isEmpty()) {
                ((ConcurrentHashMap) this.a).putAll(this.b);
            } else {
                ((ConcurrentHashMap) this.a).putAll(LIZ());
            }
        } else {
            ((ConcurrentHashMap) this.a).putAll(LIZ());
        }
        addSendLogFilter(C918280ZtX.class, new C918280ZtX());
    }

    public static Map LIZ() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        C921690Zz2 c921690Zz2 = new C921690Zz2();
        concurrentHashMap.put(Room.class, c921690Zz2);
        concurrentHashMap.put(IRoom.class, c921690Zz2);
        concurrentHashMap.put(CompleteLog.class, new C286330B4a());
        concurrentHashMap.put(SendGiftResultLog.class, new C1645670sok());
        concurrentHashMap.put(C1HH6.class, new C21061717Nk());
        concurrentHashMap.put(C1HH5.class, new C21061617Nj());
        concurrentHashMap.put(FollowLog.class, new C21057817Lx());
        concurrentHashMap.put(C913950ZmY.class, new C928230a9a());
        concurrentHashMap.put(LinkCrossRoomLog.class, new C1592030rQE());
        concurrentHashMap.put(C21057317Ls.class, new C21057117Lq());
        concurrentHashMap.put(ILiveChatChannelLogger.class, new C1592020rQD());
        C274770Aj2 c274770Aj2 = new C274770Aj2();
        c274770Aj2.put("event_page", "live_take_detail");
        concurrentHashMap.put(C274780Aj3.class, c274770Aj2);
        concurrentHashMap.put(IMiddlewarePageFilter.class, c274770Aj2);
        concurrentHashMap.put(ClickSourceLog.class, new C957820avJ());
        C1816606xF c1816606xF = new C1816606xF();
        concurrentHashMap.put(User.class, c1816606xF);
        concurrentHashMap.put(IBaseUser.class, c1816606xF);
        concurrentHashMap.put(C210259179q.class, new C210258179p());
        concurrentHashMap.put(C1HH2.class, new C17NJ());
        concurrentHashMap.put(C1HH3.class, new C1465800o8d());
        concurrentHashMap.put(C1HH4.class, new C17NK());
        concurrentHashMap.put(RemoveStagingFlagLog.class, new C21061517Ni());
        concurrentHashMap.put(RecommendSourceLog.class, new C0B0B());
        concurrentHashMap.put(LiveShareLog.class, new C17NS());
        concurrentHashMap.put(LiveEndPageLog.class, new C940770aTo());
        concurrentHashMap.put(LiveSearchLog.class, new C276340AlZ());
        concurrentHashMap.put(C941020aUD.class, new C941010aUC());
        C275050AjU c275050AjU = new C275050AjU();
        concurrentHashMap.put(LiveAdLog.class, c275050AjU);
        concurrentHashMap.put(ILiveAdLog.class, c275050AjU);
        concurrentHashMap.put(LiveDrawerLog.class, new C274790Aj4());
        concurrentHashMap.put(C1777606qx.class, new C921700Zz3());
        concurrentHashMap.put(LinkmicSceneData.class, new C0CES());
        concurrentHashMap.put(C278280Aoh.class, new C278270Aog());
        concurrentHashMap.put(C16005068i.class, new C1816506xE());
        concurrentHashMap.put(ReportPkParamLog.class, new C1957007en());
        concurrentHashMap.put(GlobalLog.class, new C281690AuC());
        concurrentHashMap.put(C308880Bwx.class, new C308870Bww());
        return concurrentHashMap;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public final InterfaceC2359281HGx removeSendLogFilter(Object obj) {
        InterfaceC2359281HGx interfaceC2359281HGx = (InterfaceC2359281HGx) ((ConcurrentHashMap) this.c).remove(obj);
        if (interfaceC2359281HGx != null) {
            interfaceC2359281HGx.A1();
        }
        return interfaceC2359281HGx;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public final <T> void unregister(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ((ConcurrentHashMap) this.a).remove(clazz);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public final boolean addSendLogFilter(Object obj, InterfaceC2359281HGx filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (((ConcurrentHashMap) this.c).containsKey(obj)) {
            return false;
        }
        ((ConcurrentHashMap) this.c).put(obj, filter);
        filter.LJJJLIIL();
        return true;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public final <T> void register(Class<? extends T> clazz, ILiveLogFilter<? extends T> filter) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(filter, "filter");
        ((ConcurrentHashMap) this.a).put(clazz, filter);
    }
}
