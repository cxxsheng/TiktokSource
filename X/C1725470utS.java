package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TickleResource;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725470utS {
    public final int LIZ;
    public final View LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final List<String> LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1725470utS)) {
            return false;
        }
        C1725470utS c1725470utS = (C1725470utS) obj;
        return this.LIZ == c1725470utS.LIZ && Intrinsics.areEqual(this.LIZIZ, c1725470utS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1725470utS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1725470utS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1725470utS.LJ) && Intrinsics.areEqual(this.LJFF, c1725470utS.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerType:");
        sb.append(this.LIZ);
        sb.append(" content:");
        sb.append(this.LIZJ);
        sb.append(" conversationId: ");
        sb.append(this.LIZLLL);
        sb.append(" sender: ");
        sb.append(this.LJ);
        sb.append(" receiver: ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public C1725470utS(View avatar, String str, int i, String str2, String str3, String str4) {
        String resourceId;
        String resourceId2;
        int animationCanvas;
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        this.LIZ = i;
        this.LIZIZ = avatar;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TickleState ");
        sb.append(this);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        List<String> listLJIIL = EmojiViewHelper.LJIIL(null, str, null);
        Intrinsics.checkNotNullExpressionValue(listLJIIL, "getValidEmojisStr(...)");
        this.LJI = listLJIIL;
        String str5 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) listLJIIL);
        str5 = str5 == null ? "" : str5;
        this.LJII = str5;
        TickleResource tickleResourceLIZ = C1725890uu8.LIZ(str5);
        if (tickleResourceLIZ != null) {
            resourceId = tickleResourceLIZ.getResourceId();
        } else {
            resourceId = null;
        }
        this.LJIIIIZZ = resourceId;
        TickleResource tickleResourceLIZ2 = C1725890uu8.LIZ(str5);
        if (tickleResourceLIZ2 != null) {
            resourceId2 = tickleResourceLIZ2.getResourceId();
        } else {
            resourceId2 = null;
        }
        C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
        String strLIZ = CommonResourceManager.LIZ(resourceId2, CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getLottieByEmoji emoji: ");
        sb2.append(str5);
        sb2.append("  path = ");
        sb2.append(strLIZ);
        sb2.append(" file exist = ");
        sb2.append(C1900090zR6.LIZ(strLIZ));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        this.LJIIIZ = strLIZ;
        this.LJIIJ = C1725890uu8.LIZJ(str5) ? 1 : 0;
        TickleResource tickleResourceLIZ3 = C1725890uu8.LIZ(str5);
        if (tickleResourceLIZ3 != null) {
            animationCanvas = tickleResourceLIZ3.getAnimationCanvas();
        } else {
            animationCanvas = 0;
        }
        this.LJIIJJI = animationCanvas;
        this.LJIIL = C1725890uu8.LIZJ(str5);
    }
}
