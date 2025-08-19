package Y;

import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.KtvInteractGroupDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes51.dex */
public class AConsumerS271S0200000_5 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS271S0200000_5 aConsumerS271S0200000_5, Object obj) {
        T topUserIdString;
        boolean zLJJI;
        KtvMusic music;
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        MusicPanel musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (musicPanel != null) {
            topUserIdString = musicPanel.getTopUserIdString();
        } else {
            topUserIdString = 0;
        }
        if (!Intrinsics.areEqual(topUserIdString, ((Ref.ObjectRef) aConsumerS271S0200000_5.l0).element)) {
            ((Ref.ObjectRef) aConsumerS271S0200000_5.l0).element = topUserIdString;
            if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                zLJJI = KtvUtilsKt.LJJI(music);
            } else {
                zLJJI = false;
            }
            ((Consumer) aConsumerS271S0200000_5.l1).accept(Boolean.valueOf(zLJJI));
        }
    }

    public static final void accept$1(AConsumerS271S0200000_5 aConsumerS271S0200000_5, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((KtvInteractGroupDialog) aConsumerS271S0200000_5.l0);
        }
        if (!((KtvGroupViewModel) aConsumerS271S0200000_5.l1).e.isDisposed()) {
            ((KtvGroupViewModel) aConsumerS271S0200000_5.l1).e.dispose();
        }
    }

    public AConsumerS271S0200000_5(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
