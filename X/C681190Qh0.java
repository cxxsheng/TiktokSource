package X;

import X.C0RJG;
import X.C1289670jYY;
import X.C2268221DjV;
import X.C677710QbO;
import X.C677730QbQ;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681190Qh0 implements C0QLQ {
    public final FragmentActivity a;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    public C681190Qh0(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        String str;
        final String albumMaterialSource;
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("tools_album_auto_film_performance_cutsame", AFLambdaS371S0000000_16.get$arr$(485));
        final ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        Parcelable parcelableExtra = data.getParcelableExtra("key_short_video_context");
        Intrinsics.checkNotNull(parcelableExtra);
        final ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableExtra;
        Iterator it = parcelableArrayListExtra.iterator();
        final int i = 0;
        final int i2 = 0;
        while (it.hasNext()) {
            if (((MediaModel) it.next()).isVideoType()) {
                i2++;
            } else {
                i++;
            }
        }
        final String stringExtra = data.getStringExtra("key_previous_page");
        if (stringExtra == null) {
            stringExtra = "video_shoot_page";
        }
        final String stringExtra2 = data.getStringExtra("ai_upload_entrance");
        if (stringExtra2 == null) {
            stringExtra2 = "general_mode";
        }
        final String stringExtra3 = data.getStringExtra("content_type");
        if (shortVideoContext.b5) {
            str = "album_content_detail";
        } else {
            str = "album_panel";
        }
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (editReportModel == null || (albumMaterialSource = editReportModel.getAlbumMaterialSource()) == null) {
            albumMaterialSource = "";
        }
        final String strLIZIZ = C1289670jYY.LIZIZ();
        CreativeMonitorExperiment.LJII("click_ai_upload", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.moment.helper.SmartVideoMediaChosenResultImpl$mobClickSmartVideo$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str2 = shortVideoContext.F;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("creation_id", str2);
                String shootWay = shortVideoContext.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                String str4 = stringExtra3;
                if (str4 == null) {
                    str4 = "ai_upload";
                }
                creativeMobEvent.appendParam("content_type", str4);
                creativeMobEvent.appendParam("content_source", "upload");
                creativeMobEvent.appendParam("pic_cnt", i);
                creativeMobEvent.appendParam("video_cnt", i2);
                int i3 = 1;
                if (i2 + i <= 1) {
                    i3 = 0;
                }
                creativeMobEvent.appendParam("is_multi_content", i3);
                creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(i2, i, 0));
                creativeMobEvent.appendParam("previous_page", stringExtra);
                creativeMobEvent.appendParam("ai_upload_entrance", stringExtra2);
                String str5 = albumMaterialSource;
                if (str5 == null) {
                    str5 = "";
                }
                creativeMobEvent.appendParam("material_source", str5);
                String str6 = C1289670jYY.LIZIZ;
                if (str6 == null) {
                    str6 = "";
                }
                creativeMobEvent.appendParam("ai_upload_from_template_id", str6);
                String str7 = strLIZIZ;
                if (str7 != null) {
                    str3 = str7;
                }
                creativeMobEvent.appendParam("ai_upload_from_group_id", str3);
                creativeMobEvent.appendParam("ai_upload_last_group_id", C0RJG.LIZ);
                if (shortVideoContext.b5) {
                    creativeMobEvent.appendParam("enter_from", "album_content_detail");
                    shortVideoContext.b5 = false;
                } else {
                    creativeMobEvent.appendParam("enter_from", "album_panel");
                }
                C677730QbQ.LIZ(creativeMobEvent, shortVideoContext);
                Map<String, Object> mapLIZIZ = C2268221DjV.LIZ().LJJLIIIIJ().LIZIZ(parcelableArrayListExtra);
                if (mapLIZIZ != null) {
                    for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                        creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                return Unit.INSTANCE;
            }
        });
        Context contextLIZIZ = C765500Tth.LIZIZ();
        if (!NetworkUtils.isNetworkAvailable(contextLIZIZ)) {
            ToolsLogUtil.e(C757250TgO.LIZIZ, "SmartVideo_", "network unavailable, return");
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f115e07, contextLIZIZ);
        } else {
            C429360Gln.LIZIZ(shortVideoContext.F, parcelableArrayListExtra, AFLambdaS314S0000000_16.get$arr$(797), new ALambdaS44S1300000_12(data, shortVideoContext, str, this, 29));
        }
    }
}
