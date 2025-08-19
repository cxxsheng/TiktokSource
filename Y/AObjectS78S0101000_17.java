package Y;

import X.C0RJL;
import X.C0SXL;
import X.C0SXM;
import X.C1FGX;
import X.C712410RqG;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class AObjectS78S0101000_17 implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS78S0101000_17 aObjectS78S0101000_17, Object obj) {
        C0SXM c0sxm = (C0SXM) aObjectS78S0101000_17.l0;
        int i = aObjectS78S0101000_17.i1;
        C0SXL c0sxl = c0sxm.LIZ;
        String str = c0sxl.LJI;
        String str2 = c0sxl.LJII;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(c0sxl.LJIIIZ, str, str2, c0sxl.LJIIIIZZ, c0sxl.LJIIJ, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(Integer.toHexString(i));
        eventMapBuilderLIZ.appendParam("color", StringBuilderCache.release(sb));
        ((EventMapBuilder) obj).appendParam(eventMapBuilderLIZ.builder());
        return null;
    }

    public static final Object invoke$0(AObjectS78S0101000_17 aObjectS78S0101000_17, Object obj) {
        AudioParams audioParams;
        C1FGX c1fgx = (C1FGX) aObjectS78S0101000_17.l0;
        int i = aObjectS78S0101000_17.i1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        if (!TextUtils.isEmpty(c1fgx.getNleAudioTrackUuid()) && (audioParams = c712410RqG.LJFF().get(c1fgx.getNleAudioTrackUuid())) != null) {
            c712410RqG.LJFF().LJJLIIIIJ(audioParams);
            audioParams.LIZLLL = 0L;
            audioParams.LJ = c1fgx.getAudioTrackDuration();
            audioParams.LJFF = i;
            audioParams.LJI = i + c1fgx.getAudioTrackDuration();
            c712410RqG.LJFF().LJJJJIZL(audioParams);
            String str = audioParams.LIZJ;
            if (str != null) {
                c1fgx.setNleAudioTrackUuid(str);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS78S0101000_17 aObjectS78S0101000_17, Object obj) {
        TextStickerData textStickerData = (TextStickerData) aObjectS78S0101000_17.l0;
        int i = aObjectS78S0101000_17.i1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        AudioParams audioParams = c712410RqG.LJFF().get(textStickerData.getNleUuid());
        if (audioParams != null) {
            c712410RqG.LJFF().LJJLIIIIJ(audioParams);
            audioParams.LIZLLL = 0L;
            audioParams.LJ = textStickerData.getAudioTrackDuration();
            audioParams.LJFF = i;
            audioParams.LJI = i + textStickerData.getAudioTrackDuration();
            c712410RqG.LJFF().LJJJJIZL(audioParams);
            String str = audioParams.LIZJ;
            if (str != null) {
                textStickerData.setNleUuid(str);
                return null;
            }
            return null;
        }
        return null;
    }

    public AObjectS78S0101000_17(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
