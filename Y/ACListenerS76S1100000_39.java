package Y;

import X.C538250Kx2;
import android.content.DialogInterface;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class ACListenerS76S1100000_39 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS76S1100000_39(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$0(ACListenerS76S1100000_39 aCListenerS76S1100000_39, DialogInterface dialogInterface, int i) {
        C538250Kx2 c538250Kx2 = new C538250Kx2(TimonMediaType.VIDEO);
        c538250Kx2.LJ = aCListenerS76S1100000_39.s0;
        TimonMedia.ExtraInfo extraInfo = new TimonMedia.ExtraInfo("bpea-hamlet-insert-album", true, false, null, false);
        FragmentActivity fragmentActivity = ((DebugPanelManager) aCListenerS76S1100000_39.l1).LJIIJJI;
        Intrinsics.checkNotNull(fragmentActivity);
        final String str = aCListenerS76S1100000_39.s0;
        final DebugPanelManager debugPanelManager = (DebugPanelManager) aCListenerS76S1100000_39.l1;
        TimonMedia.insertAlbum(fragmentActivity, c538250Kx2, extraInfo, new TimonMediaCallback<Uri>() { // from class: X.12E3
            @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
            public final void LIZ(int i2, Uri uri, String str2) {
                if (i2 == ResultCode.RESULT_OK.getValue() && uri != null) {
                    Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
                    HamletCacheManager.LJII(str, HamletCacheManager.ResType.MEDIA);
                    FragmentActivity fragmentActivity2 = debugPanelManager.LJIIJJI;
                    Intrinsics.checkNotNull(fragmentActivity2);
                    C12TL.LJ(fragmentActivity2, "保存成功", new DuxToastCenterLocation(0, 0));
                    return;
                }
                FragmentActivity fragmentActivity3 = debugPanelManager.LJIIJJI;
                Intrinsics.checkNotNull(fragmentActivity3);
                C12TL.LJ(fragmentActivity3, "保存失败", new DuxToastCenterLocation(0, 0));
            }
        });
    }

    public static final void onClick$1(ACListenerS76S1100000_39 aCListenerS76S1100000_39, DialogInterface dialogInterface, int i) {
        UpdateHelper updateHelper = (UpdateHelper) aCListenerS76S1100000_39.l1;
        String str = aCListenerS76S1100000_39.s0;
        updateHelper.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("update_type", "prop_reminder");
        eventMapBuilderNewBuilder.appendParam("prop_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("app_update_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateHelper", "com.ss.android.ugc.aweme.update.UpdateHelper", "modUpdateCancel", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
    }
}
