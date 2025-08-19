package X;

import android.view.View;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import java.util.Map;

/* renamed from: X.0D14, reason: invalid class name */
/* loaded from: classes53.dex */
public interface C0D14 {
    void appendBtmToken(View view, String str, Map<String, ? extends Object> map);

    IEntranceInfo getEntranceInfo();

    String getQueryParam(String str);

    Map<String, Object> recordInfo();

    void replaceOrAppendParam(String str, String str2);
}
