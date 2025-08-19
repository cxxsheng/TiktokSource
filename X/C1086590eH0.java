package X;

import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharePlatformApi.SupportLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086590eH0 implements InterfaceC1086620eH3 {
    public static final C1086590eH0 LIZ = new C1086590eH0();
    public static final List<String> LIZIZ;
    public static final boolean LIZJ;
    public static final List<Object> LIZLLL;

    @Override // X.InterfaceC1086620eH3
    public final boolean LIZ() {
        return LIZJ;
    }

    @Override // X.InterfaceC1086620eH3
    public final List<Object> LIZIZ() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1086620eH3
    public final List<String> getChannelList() {
        return LIZIZ;
    }

    static {
        SceneType sceneType = SceneType.all;
        LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.shareplatform.getValue(), ChannelKey.visualizeAweme.getValue(), ChannelKey.copyData.getValue(), ChannelKey.hangoutAndLearningDebugEntry.getValue());
        LIZJ = true;
        LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
    }

    @Override // X.InterfaceC1086620eH3
    public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        return false;
    }
}
