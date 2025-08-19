package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.pixelplastic.ApplyTemplateVeDiffInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m5P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386920m5P {
    public final Function1<PlaceholderAweme.StatusType, Unit> LIZ;
    public final Function1<Integer, Aweme> LIZIZ;
    public final Function0<InterfaceC741680SwN> LIZJ;
    public final Function1<String, AVMusic> LIZLLL;
    public final Function1<String, CKGenericTemplateModel> LJ;
    public final Function1<String, List<CKGenericTemplateModel>> LJFF;
    public final Function1<String, List<String>> LJI;
    public final Function1<String, Boolean> LJII;
    public final Function1<String, List<ApplyTemplateVeDiffInfo>> LJIIIIZZ;
    public final Function1<String, String> LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1386920m5P(Function1<? super PlaceholderAweme.StatusType, Unit> addOrUpdatePlaceHolder, Function1<? super Integer, ? extends Aweme> getAwemeByPosition, Function0<? extends InterfaceC741680SwN> getCurrentPack, Function1<? super String, ? extends AVMusic> getMusicByPackId, Function1<? super String, CKGenericTemplateModel> getTemplateModelByPackId, Function1<? super String, ? extends List<CKGenericTemplateModel>> getRecommendTemplateList, Function1<? super String, ? extends List<String>> getRecommendIdList, Function1<? super String, Boolean> isTarotTaskFinished, Function1<? super String, ? extends List<ApplyTemplateVeDiffInfo>> getTemplateChangeInfo, Function1<? super String, String> getAutoAddTemplateSlotId) {
        Intrinsics.checkNotNullParameter(addOrUpdatePlaceHolder, "addOrUpdatePlaceHolder");
        Intrinsics.checkNotNullParameter(getAwemeByPosition, "getAwemeByPosition");
        Intrinsics.checkNotNullParameter(getCurrentPack, "getCurrentPack");
        Intrinsics.checkNotNullParameter(getMusicByPackId, "getMusicByPackId");
        Intrinsics.checkNotNullParameter(getTemplateModelByPackId, "getTemplateModelByPackId");
        Intrinsics.checkNotNullParameter(getRecommendTemplateList, "getRecommendTemplateList");
        Intrinsics.checkNotNullParameter(getRecommendIdList, "getRecommendIdList");
        Intrinsics.checkNotNullParameter(isTarotTaskFinished, "isTarotTaskFinished");
        Intrinsics.checkNotNullParameter(getTemplateChangeInfo, "getTemplateChangeInfo");
        Intrinsics.checkNotNullParameter(getAutoAddTemplateSlotId, "getAutoAddTemplateSlotId");
        this.LIZ = addOrUpdatePlaceHolder;
        this.LIZIZ = getAwemeByPosition;
        this.LIZJ = getCurrentPack;
        this.LIZLLL = getMusicByPackId;
        this.LJ = getTemplateModelByPackId;
        this.LJFF = getRecommendTemplateList;
        this.LJI = getRecommendIdList;
        this.LJII = isTarotTaskFinished;
        this.LJIIIIZZ = getTemplateChangeInfo;
        this.LJIIIZ = getAutoAddTemplateSlotId;
    }
}
