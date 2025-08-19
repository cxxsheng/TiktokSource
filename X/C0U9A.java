package X;

import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0U9A, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9A implements MessageCenter.Listener {
    public String a = "";
    public String b = "";
    public boolean c = true;
    public final LinkedHashMap<String, List<NormalTrackTimeStamp>> d = new LinkedHashMap<>();
    public final LinkedHashMap<String, ExtraParams> e = new LinkedHashMap<>();
    public int f = 0;

    public C0U9A() {
        MessageCenter.init();
        MessageCenter.addListener(this);
    }

    public final void LIZ(int i) {
        if (!this.c) {
            return;
        }
        Iterator<Map.Entry<String, List<NormalTrackTimeStamp>>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            List<NormalTrackTimeStamp> value = it.next().getValue();
            if (!CollectionUtils.isEmpty(value)) {
                Iterator<NormalTrackTimeStamp> it2 = value.iterator();
                while (it2.hasNext()) {
                    if (it2.next().getPts() > i) {
                        it2.remove();
                    }
                }
            }
        }
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (i == 28) {
            this.a = str;
        }
    }
}
