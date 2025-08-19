package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import java.io.Serializable;
import org.json.JSONObject;

/* renamed from: X.0VvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817590VvW extends C818150VwQ {
    public Aweme a;
    public final C817600VvX b = new QViewModel() { // from class: X.0VvX
    };

    static {
        new Object() { // from class: X.0VvY
        };
    }

    public final JSONObject T() {
        Fragment fragment;
        Bundle arguments;
        Serializable serializable;
        PlayletVideoParam playletVideoParam;
        VideoItemParams videoItemParams = this.videoItemParams;
        String logExtra = null;
        if (videoItemParams == null || (fragment = videoItemParams.fragment) == null || (arguments = fragment.getArguments()) == null || (serializable = arguments.getSerializable("playlet_video_list_params")) == null) {
            return null;
        }
        if (serializable instanceof PlayletVideoParam) {
            playletVideoParam = (PlayletVideoParam) serializable;
        } else {
            playletVideoParam = null;
        }
        AhaUtil.Companion.getClass();
        Json json = Json.INSTANCE;
        if (playletVideoParam != null) {
            logExtra = playletVideoParam.getLogExtra();
        }
        return json.string2JSONObject(logExtra);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0217  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r18) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C817590VvW.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
