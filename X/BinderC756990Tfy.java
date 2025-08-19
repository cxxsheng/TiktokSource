package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameThemeUtils;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.cut_ui.CutResultData;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class BinderC756990Tfy extends AbstractBinderC757100Tg9 {
    public final NewMvItem b;
    public final ShortVideoContext c;

    public BinderC756990Tfy(NewMvItem newMvItem, ShortVideoContext shortVideoContext) {
        this.b = newMvItem;
        this.c = shortVideoContext;
    }

    @Override // X.AbstractBinderC757100Tg9
    public final Intent LIZ(Activity activity, Intent data) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        CutResultData cutResultData = (CutResultData) data.getParcelableExtra("compile_data");
        if (cutResultData == null) {
            return null;
        }
        String stringExtra = data.getStringExtra("cut_template_aspect_ratio");
        int intExtra = data.getIntExtra("cut_template_width", 0);
        int intExtra2 = data.getIntExtra("cut_template_height", 0);
        NewMvItem newMvItem = this.b;
        ShortVideoContext shortVideoContext = this.c;
        CutSameThemeUtils.LIZ.getClass();
        ArrayList<AVChallenge> arrayList = CutSameThemeUtils.LIZLLL;
        InteractStickerStruct interactStickerStruct = CutSameThemeUtils.LJ;
        FlashMobExtraData flashMobExtraData = CutSameThemeUtils.LJFF;
        Intent intent = new Intent();
        Workspace workspaceLIZ = C1FEZ.LIZ();
        intent.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        intent.putExtra("workspace", workspaceLIZ);
        ArrayList<MediaItem> arrayList2 = cutResultData.e;
        if (arrayList2 != null && (!arrayList2.isEmpty())) {
            Pair pairLJ = C756980Tfx.LJ(intExtra, intExtra2, stringExtra);
            ArrayList arrayList3 = new ArrayList();
            Iterator<MediaItem> it = arrayList2.iterator();
            while (it.hasNext()) {
                MediaItem next = it.next();
                if (next.c && next.q.length() > 0) {
                    if (next.g == 0 && next.h.length() <= 0) {
                        str2 = next.l;
                    } else {
                        str2 = next.q;
                    }
                    EditVideoSegment editVideoSegment = new EditVideoSegment(str2, null, new VideoFileInfo(((Number) pairLJ.getFirst()).intValue(), ((Number) pairLJ.getSecond()).intValue(), next.k, 0, 0, -1, -1, -1, 0, false, 0, 0));
                    long j = next.f13791m;
                    editVideoSegment.setVideoCutInfo(new VideoCutInfo(j, j + next.k, 1.0f, 0));
                    arrayList3.add(editVideoSegment);
                }
                if (next.c && next.q.length() == 0) {
                    Throwable th = new Throwable();
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(th, "CutSameThemeUtilsMigration.getPreviewInfo mediaSrcPath isEmpty");
                }
            }
            z = false;
            EditPreviewInfo editPreviewInfoLIZ = new C701980RYr(0, 0, 15).LIZ(arrayList3);
            Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
            VideoQualityWatchDog.LJJIIJZLJL(shortVideoContext, intExtra, intExtra2, editPreviewInfoLIZ);
        } else {
            z = false;
        }
        C756980Tfx.LIZLLL(activity, cutResultData, newMvItem, shortVideoContext, intent, arrayList, interactStickerStruct, flashMobExtraData);
        if (C701690RXo.LJ().LIZ != null) {
            z = true;
        }
        intent.putExtra("extra_mv_save_original_music", z);
        ShortVideoContext shortVideoContext2 = this.c;
        if (shortVideoContext2 != null && (str = shortVideoContext2.e6) != null) {
            intent.putExtra("extra_mv_entrance", str);
        }
        return intent;
    }
}
