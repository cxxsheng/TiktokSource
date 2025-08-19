package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0nFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1431870nFu extends AbstractC1432810nHQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final LiveEffectContextFactoryDelegate$Type c;
    public final String d;
    public final C951570alE e;
    public final C951570alE f;
    public final MutableLiveData<Boolean> g;
    public final C1431890nFw h;

    public void Zk1(Sticker sticker, LiveEffectScene scene) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1431870nFu.class, "stickerDownloadStartEvent", "getStickerDownloadStartEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1431870nFu.class, "stickerDownloadCompleteEvent", "getStickerDownloadCompleteEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0nFw] */
    public C1431870nFu(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.c = type;
        this.d = "live_camera_move";
        this.e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(type).LIZ().LLZL("live_camera_move") > 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = new MutableLiveData<>(Boolean.valueOf(z));
        final C1427990n9e c1427990n9e = (C1427990n9e) this;
        this.h = new InterfaceC1435930nMS() { // from class: X.0nFw
            @Override // X.InterfaceC1435930nMS
            public final void LIZ(String panel, List stickerList, boolean z2) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                if (Intrinsics.areEqual(panel, c1427990n9e.d)) {
                    c1427990n9e.g.setValue(Boolean.valueOf(z2));
                }
            }
        };
    }
}
