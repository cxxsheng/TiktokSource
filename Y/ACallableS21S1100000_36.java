package Y;

import X.C0FQE;
import X.C1723450uqC;
import X.C1733320v67;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1837050xnQ;
import X.C1837060xnR;
import X.C1848050y5A;
import X.C1849560y7b;
import X.C1851580yAr;
import X.C1854550yFe;
import X.C1858460yLx;
import X.C20433414qf;
import X.C20433614qh;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.im.core.client.LiveConsultBoxModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.CommandEnterGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public class ACallableS21S1100000_36 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS21S1100000_36 aCallableS21S1100000_36) throws JSONException {
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        C1849560y7b c1849560y7b = (C1849560y7b) aCallableS21S1100000_36.l1;
        String str = c1849560y7b.LIZLLL;
        String str2 = aCallableS21S1100000_36.s0;
        String str3 = c1849560y7b.LIZJ;
        iMUserRepository.getClass();
        IMUserRepository.LJJIJL(str, str2, null, str3, true);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS21S1100000_36 aCallableS21S1100000_36) {
        PlatformAbility.LIZIZ.getMoment().LJJLIIIJ((IconInfo) aCallableS21S1100000_36.l1, aCallableS21S1100000_36.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS21S1100000_36 aCallableS21S1100000_36) {
        FragmentActivity fragmentActivity;
        Activity activityLJ = C1740710vI2.LJ();
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null) {
            C1837050xnQ c1837050xnQ = new C1837060xnR().LIZ;
            c1837050xnQ.LIZJ = 1;
            c1837050xnQ.LIZLLL = aCallableS21S1100000_36.s0;
            c1837050xnQ.LJFF = (Bundle) aCallableS21S1100000_36.l1;
            CommandEnterGroupDialog.Companion.getClass();
            CommandEnterGroupDialog commandEnterGroupDialog = new CommandEnterGroupDialog();
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNull(supportFragmentManager);
            commandEnterGroupDialog.showDialog(supportFragmentManager, "CommandEnterGroupDialog", c1837050xnQ);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS21S1100000_36 aCallableS21S1100000_36) {
        String str;
        BaseInfo baseInfo = (BaseInfo) aCallableS21S1100000_36.l1;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getMoment().LJJJJJL(baseInfo) != 1) {
            str = "unread";
        } else {
            str = "read";
        }
        C1851580yAr.LIZIZ(baseInfo, "story_circle_click", str, platformAbility.getMoment().LJJJJI((BaseInfo) aCallableS21S1100000_36.l1), aCallableS21S1100000_36.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS21S1100000_36 aCallableS21S1100000_36) {
        C1848050y5A c1848050y5A;
        SharePackage sharePackage;
        IImShareCallback iImShareCallback;
        C1848050y5A c1848050y5A2 = (C1848050y5A) aCallableS21S1100000_36.l1;
        boolean zLIZ = C1733320v67.LIZ(c1848050y5A2.LJIIIIZZ, aCallableS21S1100000_36.s0, c1848050y5A2.LJIIJ, c1848050y5A2.LJIIIZ);
        if (zLIZ && (sharePackage = (c1848050y5A = (C1848050y5A) aCallableS21S1100000_36.l1).LJIIJJI) != null && (iImShareCallback = c1848050y5A.LJIIIZ) != null) {
            iImShareCallback.onPreShare(sharePackage);
        }
        return Boolean.valueOf(zLIZ);
    }

    public static final Object call$6(ACallableS21S1100000_36 aCallableS21S1100000_36) {
        String str;
        new C1854550yFe();
        SharePackage sharePackage = (SharePackage) aCallableS21S1100000_36.l1;
        Serializable serializable = sharePackage.getExtras().getSerializable("share_cur_content");
        if ((serializable instanceof BaseContent) && serializable != null) {
            str = "chat_forward";
        } else {
            str = "";
        }
        C1854550yFe.LLILZIL(sharePackage, null, true, false, str, aCallableS21S1100000_36.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0yLW] */
    public static final Object call$0(ACallableS21S1100000_36 aCallableS21S1100000_36) {
        LiveConsultBoxModelImpl liveConsultBoxModelImplLIZ = C1858460yLx.LIZ();
        String uid = aCallableS21S1100000_36.s0;
        liveConsultBoxModelImplLIZ.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Conversation conversationLLII = C20433614qh.LJIILL().LLII(uid);
        if (conversationLLII == null) {
            ArrayList arrayList = new ArrayList();
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            arrayList.add(strLIZ);
            arrayList.add(aCallableS21S1100000_36.s0);
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            final IRequestListener iRequestListener = (IRequestListener) aCallableS21S1100000_36.l1;
            ?? r2 = new IRequestListener<Conversation>() { // from class: X.0yLW
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    iRequestListener.onFailure(iMError);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    iRequestListener.onSuccess(conversation);
                }
            };
            c20433414qfLIZ.getClass();
            List<Long> listLJI = C1748690vUu.LJI(arrayList);
            if (((ArrayList) listLJI).isEmpty()) {
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LIZJ = "uidList is empty";
                r2.onFailure(iMError);
            } else {
                C20433614qh.LJ().LLILZIL(listLJI, r2);
            }
        } else {
            ((IRequestListener) aCallableS21S1100000_36.l1).onSuccess(conversationLLII);
        }
        return Unit.INSTANCE;
    }

    public ACallableS21S1100000_36(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
