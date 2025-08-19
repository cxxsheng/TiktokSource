package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eK8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088530eK8 extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others, SceneType.meteor});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082b87);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.ADD_CHAPTER.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082b87);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        return !C19UF.LJI(this.LIZ.LIZ());
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        return C19UF.LIZIZ(this.LIZ.LIZ());
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            C19UG c19ugLJJIJIIJI = ShareActionImpl.LJJJLIIL().LJJIJIIJI(this.LIZ.LIZ());
            if (c19ugLJJIJIIJI != null) {
                c19ugLJJIJIIJI.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("AddChapterFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("group_id", this.LIZ.LIZ().getAid());
        eventMapBuilderNewBuilder.appendParam("available_function", C19UF.LIZJ(this.LIZ.LIZ()));
        eventMapBuilderNewBuilder.appendParam("chapter_status", C19UF.LIZLLL(this.LIZ.LIZ()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.AddChapterFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.AddChapterFunction", "onFunctionShow", "()V", "0");
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        boolean z;
        Bundle extras;
        String string;
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        Aweme aweme = this.LIZ.LIZ();
        List<? extends InterfaceC1082590eAY> list = LJII;
        if (!C1085300eEv.LIZ(list, interfaceC1082590eAYLIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canShow >>> false checkSupport = ");
            sb.append(C1085300eEv.LIZ(list, interfaceC1082590eAYLIZIZ));
            sb.append(", sceneType = ");
            sb.append(interfaceC1082590eAYLIZIZ);
            C19UF.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        SharePackage sharePackage = this.LIZ.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        if (!Intrinsics.areEqual("personal_homepage", str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canShow >>> false, enterFrom == ");
            sb2.append(str);
            sb2.append("  Non-personal_homepage scene");
            C19UF.LIZ(StringBuilderCache.release(sb2));
            return false;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video == null || video.getDuration() <= 60000) {
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("canShow >>> ");
        if (C21629519e6.LJJJJLL(aweme) && C21629519e6.LJJLIIJ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        sb3.append(z);
        sb3.append(" , AwemeUtils.isSelfAweme(aweme) = ");
        sb3.append(C21629519e6.LJJJJLL(aweme));
        sb3.append(",AwemeUtils.isVideo(aweme) = ");
        sb3.append(C21629519e6.LJJLIIJ(aweme));
        C19UF.LIZ(StringBuilderCache.release(sb3));
        if (!C21629519e6.LJJJJLL(aweme) || !C21629519e6.LJJLIIJ(aweme)) {
            return false;
        }
        return true;
    }
}
