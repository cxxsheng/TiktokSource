package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnClickMoreGamesListItemApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnClickToMiniGamesBoxApiInvokeParamBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492590JDi {
    public final IApiRuntimeBase LIZ;
    public final IApiRuntimeBase LIZIZ;

    public C492590JDi(IApiRuntimeBase iApiRuntimeBase, IApiRuntimeBase current) {
        Intrinsics.checkNotNullParameter(current, "current");
        this.LIZ = current;
        this.LIZIZ = iApiRuntimeBase;
    }

    public final void LIZIZ(int i, String str) {
        OnClickToMiniGamesBoxApiInvokeParamBuilder onClickToMiniGamesBoxApiInvokeParamBuilderCreate = OnClickToMiniGamesBoxApiInvokeParamBuilder.create();
        Intrinsics.checkNotNullExpressionValue(onClickToMiniGamesBoxApiInvokeParamBuilderCreate, "create()");
        IApiRuntimeBase iApiRuntimeBase = this.LIZIZ;
        if (iApiRuntimeBase != null) {
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase iApiRuntimeBase2 = this.LIZ;
            onClickToMiniGamesBoxApiInvokeParamBuilderCreate.errCode(Integer.valueOf(i));
            onClickToMiniGamesBoxApiInvokeParamBuilderCreate.errMsg(str);
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onClickToMiniGamesBoxApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.errCode(errCode).errMsg(errMsg).build()");
            iApiRuntimeBase.handleApiInvoke(companion.create(iApiRuntimeBase2, "onClickToMiniGamesBox", bdpCpApiInvokeParamBuild).build());
        }
    }

    public final void LIZ(int i, String str, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        OnClickMoreGamesListItemApiInvokeParamBuilder onClickMoreGamesListItemApiInvokeParamBuilderCreate = OnClickMoreGamesListItemApiInvokeParamBuilder.create();
        Intrinsics.checkNotNullExpressionValue(onClickMoreGamesListItemApiInvokeParamBuilderCreate, "create()");
        IApiRuntimeBase iApiRuntimeBase = this.LIZIZ;
        if (iApiRuntimeBase != null) {
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase iApiRuntimeBase2 = this.LIZ;
            onClickMoreGamesListItemApiInvokeParamBuilderCreate.errCode(Integer.valueOf(i));
            onClickMoreGamesListItemApiInvokeParamBuilderCreate.errMsg(str);
            onClickMoreGamesListItemApiInvokeParamBuilderCreate.from(from);
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onClickMoreGamesListItemApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.errCode(errCode).…rrMsg).from(from).build()");
            iApiRuntimeBase.handleApiInvoke(companion.create(iApiRuntimeBase2, "onClickMoreGamesListItem", bdpCpApiInvokeParamBuild).build());
        }
    }
}
