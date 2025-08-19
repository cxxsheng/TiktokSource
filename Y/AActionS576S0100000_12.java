package Y;

import X.AbstractC524520Kat;
import X.C0KLH;
import X.C20437514rK;
import X.InterfaceC543840LEl;
import X.InterfaceC679930Qey;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.MarkReadMsgIdData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareStage;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class AActionS576S0100000_12 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public static final void run$2(AActionS576S0100000_12 aActionS576S0100000_12) {
        ((AbstractC524520Kat) aActionS576S0100000_12.l0).LIZIZ();
    }

    public static final void run$8(AActionS576S0100000_12 aActionS576S0100000_12) {
        ((InterfaceC679930Qey) aActionS576S0100000_12.l0).dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$0(AActionS576S0100000_12 aActionS576S0100000_12) {
        DmtLoadingDialog dmtLoadingDialog = (DmtLoadingDialog) ((Ref.ObjectRef) aActionS576S0100000_12.l0).element;
        if (dmtLoadingDialog != null) {
            dmtLoadingDialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$1(AActionS576S0100000_12 aActionS576S0100000_12) {
        DmtLoadingDialog dmtLoadingDialog = (DmtLoadingDialog) ((Ref.ObjectRef) aActionS576S0100000_12.l0).element;
        if (dmtLoadingDialog != null) {
            dmtLoadingDialog.dismiss();
        }
    }

    public static final void run$6(AActionS576S0100000_12 aActionS576S0100000_12) {
        C0KLH c0klh = (C0KLH) aActionS576S0100000_12.l0;
        if (c0klh != null) {
            c0klh.onComplete();
        }
    }

    public static final void run$7(AActionS576S0100000_12 aActionS576S0100000_12) {
        C0KLH c0klh = (C0KLH) aActionS576S0100000_12.l0;
        if (c0klh != null) {
            c0klh.onComplete();
        }
    }

    public static final void run$4(AActionS576S0100000_12 aActionS576S0100000_12) throws Throwable {
        if (SettingServiceImpl.LIZ().setPushSettingItem("everphoto_auth", ((CloudAlbumServiceImpl) aActionS576S0100000_12.l0).getEverphotoAuthVersion()) != null) {
        } else {
            throw new Throwable("response is null");
        }
    }

    public static final void run$5(AActionS576S0100000_12 aActionS576S0100000_12) {
        ((ShareDataWrapService) aActionS576S0100000_12.l0).LIZIZ.LJIILLIIL(ShareStage.SHARE_FINISH, 100);
        InterfaceC543840LEl interfaceC543840LEl = ((ShareDataWrapService) aActionS576S0100000_12.l0).LIZIZ.LJJLIIIIJ;
        if (interfaceC543840LEl != null) {
            interfaceC543840LEl.onFinish();
        }
    }

    public static final void run$3(AActionS576S0100000_12 aActionS576S0100000_12) {
        String strLIZIZ;
        List<Pair<Long, Long>> msgId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("comple ");
        sb.append(C20437514rK.LIZIZ((MarkReadMsgIdData) aActionS576S0100000_12.l0));
        IMLog.LIZ(StringBuilderCache.release(sb));
        Lazy lazy = IMOnceViewMsgHelper.LIZ;
        Keva repo = Keva.getRepo("IMOnceViewMsg");
        MarkReadMsgIdData markReadMsgIdData = (MarkReadMsgIdData) aActionS576S0100000_12.l0;
        if (markReadMsgIdData != null && (msgId = markReadMsgIdData.getMsgId()) != null && !msgId.isEmpty()) {
            strLIZIZ = C20437514rK.LIZIZ((MarkReadMsgIdData) aActionS576S0100000_12.l0);
        } else {
            strLIZIZ = "";
        }
        repo.storeString("mark_read_error", strLIZIZ);
    }

    public AActionS576S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
