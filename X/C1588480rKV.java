package X;

import android.graphics.Rect;
import android.graphics.Typeface;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588480rKV {
    public int LIZ;
    public Typeface LIZIZ;
    public int LIZJ;
    public Rect LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public Integer LJI;
    public Integer LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public MessageSceneType LJIIL;

    public C1588480rKV() {
        C1303410jui.LIZJ();
        C1303410jui.LIZJ();
    }

    public final String toString() {
        Object objValueOf;
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextMessageStyleConfig{messageTextSizeInPx=");
        sb.append(this.LIZ);
        sb.append(", messageTypeface=");
        Typeface typeface = this.LIZIZ;
        String string2 = "null";
        if (typeface == null) {
            objValueOf = "null";
        } else {
            objValueOf = Integer.valueOf(typeface.getStyle());
        }
        sb.append(objValueOf);
        sb.append(", messageMinHeight=");
        sb.append(this.LIZJ);
        sb.append(", messagePadding=");
        Rect rect = this.LIZLLL;
        if (rect == null) {
            string = "null";
        } else {
            string = rect.toString();
        }
        sb.append(string);
        sb.append(", countTextSizeInPx=");
        sb.append(this.LJIIIIZZ);
        sb.append(", countTextColor=");
        sb.append(this.LJIIIZ);
        sb.append(", countTextMinHeight=");
        sb.append(this.LJIIJ);
        sb.append(", countTextBackgroundResId=");
        sb.append(this.LJIIJJI);
        sb.append(", textSceneType=");
        MessageSceneType messageSceneType = this.LJIIL;
        if (messageSceneType != null) {
            string2 = messageSceneType.toString();
        }
        sb.append(string2);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
