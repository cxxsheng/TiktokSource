package X;

import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import java.util.HashMap;

/* renamed from: X.0Q8K, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0Q8K extends InterfaceC669510Q7u {
    void LJIIIIZZ();

    void LJIIJJI();

    Object getCurrentSeiParseResultData();

    String getCurrentSingUserIdString();

    HashMap<String, Object> getKtvEnterRoomExtraParam();

    Object getKtvSeiModelObject();

    void onKtvVideoStateChange(VideoStateSeiData videoStateSeiData);
}
