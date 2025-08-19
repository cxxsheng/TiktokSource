package X;

import com.bytedance.live.livelink.kmp.impl.base.params.model.LiveRtcVideoParam;
import com.bytedance.live.livelink.kmp.impl.base.params.model.PushBase;
import com.bytedance.live.livelink.kmp.impl.base.params.model.RtcExtInfoRoot;
import com.bytedance.live.livelink.kmp.impl.base.params.model.RtcMixParam;
import com.bytedance.live.livelink.kmp.impl.base.params.model.RtcPerformanceProfiles;
import com.bytedance.live.livelink.kmp.impl.base.params.model.SdkParamRoot;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21255117zu extends AbstractC21246917ya {
    public static final C09SI LJ;
    public static final C21255117zu LJFF = new C21255117zu();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{RtcExtInfoRoot.class, InterfaceC21255317zw.class, LiveRtcVideoParam.class, InterfaceC21255417zx.class, RtcMixParam.class, RtcPerformanceProfiles.class, SdkParamRoot.class, PushBase.class, InterfaceC21255017zt.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.RtcExtInfoRoot", "__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.LiveRtcEngineConfig", "__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.LiveRtcVideoParam", "__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.VideoParam", "__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.RtcMixParam", "__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.RtcPerformanceProfiles", "__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.SdkParamRoot", "__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.PushBase", "__serializable_object__.com.bytedance.live.livelink.kmp.impl.base.params.model.MixOnClient"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09SI] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09SI
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C21255117zu.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        RtcExtInfoRoot.LLLLZLL.getClass();
        InterfaceC21255317zw.LLLLLZL.getClass();
        LiveRtcVideoParam.LLLLZ.getClass();
        InterfaceC21255417zx.LLLZI.getClass();
        RtcMixParam.LLLLZLLIL.getClass();
        RtcPerformanceProfiles.LLLLZLLLI.getClass();
        SdkParamRoot.LLLZ.getClass();
        PushBase.LLLLZIL.getClass();
        InterfaceC21255017zt.LLLLZI.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(RtcExtInfoRoot.class, RtcExtInfoRoot.Companion.LJ), TuplesKt.to(InterfaceC21255317zw.class, C21255217zv.LIZJ), TuplesKt.to(LiveRtcVideoParam.class, LiveRtcVideoParam.Companion.LJII), TuplesKt.to(InterfaceC21255417zx.class, C21255517zy.LJFF), TuplesKt.to(RtcMixParam.class, RtcMixParam.Companion.LJ), TuplesKt.to(RtcPerformanceProfiles.class, RtcPerformanceProfiles.Companion.LIZJ), TuplesKt.to(SdkParamRoot.class, SdkParamRoot.Companion.LIZJ), TuplesKt.to(PushBase.class, PushBase.Companion.LJI), TuplesKt.to(InterfaceC21255017zt.class, C21254917zs.LIZLLL));
    }
}
