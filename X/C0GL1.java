package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0GL1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GL1 extends C0GL4<Unit> {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final C0GLE LIZIZ;
    public final Context LIZJ;
    public final AICreationModel LIZLLL;
    public final List<String> LJ;
    public final AICreationRetryContext LJFF;
    public final boolean LJI;
    public final LoraUgcPrompt LJII;
    public final String LJIIIIZZ;

    static {
        new C0GL3();
    }

    public final void LIZ() {
        if (!NetworkUtils.isNetworkAvailable(this.LIZJ)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.LIZJ);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCLoraUnifyJumper$startWithMultiPortrait$1(this, C2268221DjV.LIZ().getAccountService().getCurrentUserID(), null), 3, null);
        }
    }

    public /* synthetic */ C0GL1(C0GL0 c0gl0) {
        this(c0gl0, new C0GLE(null, null, 3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GL1(C0GL0 commonData, C0GLE bizData) {
        boolean zAreEqual;
        LoraUgcPrompt ugcPrompts;
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZ;
        AICreationModel aICreationModel = commonData.LIZJ;
        this.LIZLLL = aICreationModel;
        this.LJ = aICreationModel.getModelIdList();
        this.LJFF = commonData.LIZJ.getLoraRetryContext();
        AIGCUGCLORAData ugcLoraData = aICreationModel.getUgcLoraData();
        if (ugcLoraData != null) {
            zAreEqual = Intrinsics.areEqual(ugcLoraData.getNeedGenerateSticker(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.LJI = zAreEqual;
        AIGCUGCLORAData ugcLoraData2 = aICreationModel.getUgcLoraData();
        if (ugcLoraData2 != null) {
            ugcPrompts = ugcLoraData2.getUgcPrompts();
        } else {
            ugcPrompts = null;
        }
        this.LJII = ugcPrompts;
        AIGCUGCLORAData ugcLoraData3 = aICreationModel.getUgcLoraData();
        this.LJIIIIZZ = ugcLoraData3 != null ? ugcLoraData3.getAiTabName() : null;
    }
}
