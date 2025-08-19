package X;

import com.mammon.audiosdk.enums.SAMICoreTokenType;

/* renamed from: X.1FGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308251FGq {
    public final int LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public final SAMICoreTokenType LIZLLL = SAMICoreTokenType.TOKEN_TO_C_D;
    public int LJ = 24000;
    public float LJFF = 1.0f;
    public String LJI = "";
    public String LJII = "";
    public final int LJIIIIZZ = 1;
    public boolean LJIIIZ = true;

    public final String toString() {
        return "TTSStreamTaskInfo(type=" + this.LIZ + ", enableTimestamp=false, token='" + this.LIZIZ + "', url='wss://sami.bytedance.com/internal/api/v1/ws', appkey='BrxvYbTLMH', sampleRate=24000, format='pcm', bitRate=64000, saveDir='" + this.LIZJ + "', tokenType=" + this.LIZLLL + ", rate=" + this.LJ + ", speed=" + this.LJFF + ", text='" + this.LJI + "', speakerId='" + this.LJII + "', isConcurrency=false, textCount=" + this.LJIIIIZZ + ", enableSentenceSeg=false, enablePlay=" + this.LJIIIZ + ')';
    }

    public C2308251FGq(int i) {
        this.LIZ = i;
    }
}
