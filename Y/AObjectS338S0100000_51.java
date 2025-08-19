package Y;

import X.C1GNV;
import X.C2335591GNu;
import X.C2354791Gzq;
import X.C2354801Gzr;
import X.C824500WFx;
import X.InterfaceC1904820zYj;
import X.InterfaceC21409018jd;
import android.text.TextUtils;
import com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.api.XResourceType;
import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import com.bytedance.kmp.performance.model.KPerfMemoryData;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.parser.SVG;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.utils.StringUtils;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostApp;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProviderImpl;
import com.ss.android.ugc.aweme.profile.api.ProfileEditPromptApi;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AObjectS338S0100000_51 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$3(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        IExternalService iExternalService = (IExternalService) obj;
        LiveHostApp.LJFF((IToolsPluginInstallCallback) aObjectS338S0100000_51.l0, iExternalService);
        return iExternalService;
    }

    public static final Object invoke$4(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        return LiveHostApp.lambda$installToolsPlugin$4((IToolsPluginInstallCallback) aObjectS338S0100000_51.l0, (Throwable) obj);
    }

    public static final Object invoke$5(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        return AwemeIpcProviderImpl.lambda$loadRecentContact$1((IpcBaseCallback) aObjectS338S0100000_51.l0, (List) obj);
    }

    public static final Object invoke$6(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        return AwemeIpcProviderImpl.lambda$loadRecentContact$2((IpcBaseCallback) aObjectS338S0100000_51.l0, (Throwable) obj);
    }

    public static final Object invoke$7(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        return ((ProfileEditSignatureFragment) aObjectS338S0100000_51.l0).lambda$initShareSignatureContainer$6((CallScope) obj);
    }

    public static final Object invoke$8(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        return ((ProfileEditNicknameFragment) aObjectS338S0100000_51.l0).lambda$initProtectedNicknameView$8((ProfileEditPromptApi.ProtectedNickname) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public AObjectS338S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$10(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        List<String> list = (List) obj;
        InterfaceC21409018jd interfaceC21409018jd = ((C2354801Gzr) aObjectS338S0100000_51.l0).v;
        if (interfaceC21409018jd != null) {
            interfaceC21409018jd.LIZ(list);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        List<String> list = (List) obj;
        InterfaceC21409018jd interfaceC21409018jd = ((C2354791Gzq) aObjectS338S0100000_51.l0).k;
        if (interfaceC21409018jd != null) {
            interfaceC21409018jd.LIZ(list);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        C1GNV c1gnv = (C1GNV) aObjectS338S0100000_51.l0;
        KPerfMemoryData it = (KPerfMemoryData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = c1gnv.b;
        it.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        it.LIZ = str;
        c1gnv.LIZ(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) {
        KPerfFrameTraceData kPerfFrameTraceData = (KPerfFrameTraceData) aObjectS338S0100000_51.l0;
        C824500WFx data = (C824500WFx) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.LIZ;
        int i = (int) (data.LIZJ / 1000);
        if (Intrinsics.areEqual(str, "Compose:setContent")) {
            kPerfFrameTraceData.LJIIJJI += i;
        } else if (Intrinsics.areEqual(str, "Compose:sendPointerEvent")) {
            kPerfFrameTraceData.LJJI += i;
        } else if (Intrinsics.areEqual(str, "Recomposer:animation")) {
            kPerfFrameTraceData.LJIJJLI += i;
        } else if (Intrinsics.areEqual(str, "Compose:measureAndLayout")) {
            kPerfFrameTraceData.LJIIJ += i;
        } else if (Intrinsics.areEqual(str, "Compose:draw")) {
            kPerfFrameTraceData.LJJ += i;
        } else if (Intrinsics.areEqual(str, "Compose:recompose")) {
            kPerfFrameTraceData.LJIL += i;
            kPerfFrameTraceData.LJIJ++;
        } else if (Intrinsics.areEqual(str, "Compose:onRemembered")) {
            kPerfFrameTraceData.LJIIIZ += i;
            kPerfFrameTraceData.LJI++;
        } else if (Intrinsics.areEqual(str, "Compose:onForgotten")) {
            kPerfFrameTraceData.LJIIIIZZ += i;
            kPerfFrameTraceData.LJFF++;
        } else if (Intrinsics.areEqual(str, "Compose:applyChanges")) {
            kPerfFrameTraceData.LJIILLIIL++;
            kPerfFrameTraceData.LJIIZILJ += i;
        } else if (!Intrinsics.areEqual(str, "composeResource.svgPainter") && !Intrinsics.areEqual(str, "composeResource.imageResource") && !Intrinsics.areEqual(str, "composeResource.vectorResource") && !Intrinsics.areEqual(str, "composeResource.painterResource")) {
            if (Intrinsics.areEqual(str, "Recomposer:recompose")) {
                kPerfFrameTraceData.LJIJJ += i;
            }
        } else {
            kPerfFrameTraceData.LJJIFFI += i;
            kPerfFrameTraceData.LJJII++;
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS338S0100000_51 aObjectS338S0100000_51, Object obj) throws IOException {
        boolean z;
        InputStream inputStreamOpen;
        String strStreamToString;
        XResourceLoadInfo xResourceLoadInfo = (XResourceLoadInfo) obj;
        if (xResourceLoadInfo.getResourceType() == XResourceType.ASSET) {
            z = true;
        } else {
            z = false;
        }
        String resourcePath = xResourceLoadInfo.getResourcePath();
        try {
            if (z) {
                inputStreamOpen = LynxEnv.inst().getAppContext().getAssets().open(resourcePath);
            } else {
                File file = new File(resourcePath);
                if (!file.exists()) {
                    InterfaceC1904820zYj interfaceC1904820zYj = (InterfaceC1904820zYj) aObjectS338S0100000_51.l0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loaded file not exist:");
                    sb.append(resourcePath);
                    ((C2335591GNu) interfaceC1904820zYj).LIZ(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
                inputStreamOpen = new FileInputStream(file);
            }
            strStreamToString = StringUtils.streamToString(inputStreamOpen);
        } catch (Exception e) {
            InterfaceC1904820zYj interfaceC1904820zYj2 = (InterfaceC1904820zYj) aObjectS338S0100000_51.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load res failed with e:");
            sb2.append(e.getMessage());
            ((C2335591GNu) interfaceC1904820zYj2).LIZ(StringBuilderCache.release(sb2));
        }
        if (TextUtils.isEmpty(strStreamToString)) {
            ((C2335591GNu) ((InterfaceC1904820zYj) aObjectS338S0100000_51.l0)).LIZ("loaded file's data is empty");
            return Unit.INSTANCE;
        }
        InterfaceC1904820zYj interfaceC1904820zYj3 = (InterfaceC1904820zYj) aObjectS338S0100000_51.l0;
        ((C2335591GNu) interfaceC1904820zYj3).LIZ.postDrawable(SVG.LIZJ(strStreamToString));
        return Unit.INSTANCE;
    }
}
