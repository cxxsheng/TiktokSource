package com.bytedance.android.live.livelink.api.multilink.media;

import X.C0CAF;
import X.C0CLF;
import X.C0CLH;
import X.C0CLL;
import X.C0CLQ;
import X.C0CLT;
import X.C316170CKu;
import X.C316180CKv;
import X.C316270CLe;
import X.C641020OyP;
import X.C641890Ozo;
import X.InterfaceC316240CLb;
import X.InterfaceC316480CLz;
import com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager$mRtcInfoListener$1;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.ss.avframework.utils.TEBundle;
import java.util.ArrayList;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes52.dex */
public interface ILinkMediaManager extends InterfaceC316480CLz {
    void LIZJ(boolean z);

    void LJFF();

    void LJIIIIZZ(String str);

    void LJIIJ(Config.InteractMode interactMode);

    void LJIIJJI(String str);

    void LJJJJL(String str);

    void LJJJJLI(String str);

    Client LJLLLLLL();

    void LJLZ(String str);

    boolean LJZ();

    Map<String, C0CLT> LJZI();

    void LL(String str);

    void LLD();

    void LLF(String str, boolean z);

    void LLFF(int i, int i2);

    void LLFFF();

    Config.MixStreamType LLFII();

    void LLFZ(C0CLF c0clf);

    void LLI(Client client, String str);

    void LLIFFJFJJ();

    void LLII(C0CAF c0caf, C316170CKu c316170CKu);

    int LLIIII();

    C0CLQ LLIIIILZ();

    void LLIIIJ(StreamType streamType, String str);

    void LLIIIL(StreamType streamType, String str);

    void LLIIIZ(C0CLL c0cll);

    void LLIIJI(C641890Ozo c641890Ozo, int i);

    C0CLT LLIIJLIL(String str);

    void LLIIL(String str);

    void LLIILII(boolean z, int i, ArrayList<String> arrayList, String str);

    void LLIILZL(C0CLF c0clf);

    void LLIIZ(C0CLL c0cll);

    void LLIL();

    void LLILII(StreamType streamType, String str);

    InterfaceC316240CLb LLILIL();

    void LLILL(StreamType streamType, String str, String str2);

    void LLILLIZIL(C641020OyP c641020OyP, C316180CKv c316180CKv);

    void LLILLJJLI(TEBundle tEBundle);

    void LLILLL(LinkPipelineManager$mRtcInfoListener$1 linkPipelineManager$mRtcInfoListener$1);

    void LLILZ(String str);

    void LLILZIL(boolean z, boolean z2, boolean z3, boolean z4, String str, C0CLH c0clh);

    C316270CLe LLILZLL();

    void LLIZ(String str);

    void LLIZLLLIL(LinkPipelineManager$mRtcInfoListener$1 linkPipelineManager$mRtcInfoListener$1);

    void LLJ(StreamType streamType, String str, String str2);

    void LLJI(StreamType streamType, String str);

    void LLJIJIL(InterfaceC316240CLb interfaceC316240CLb, String str);

    void LLJILJIL(Map<String, C0CLT> map);

    void disableRemoteOrientation();

    void startVideoCapture();

    void stopVideoCapture();

    void switchVideoCapture(int i);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StreamType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StreamType[] $VALUES;
        public static final StreamType AUDIO;
        public static final StreamType AUDIO_VIDEO;
        public static final StreamType VIDEO;

        public static EnumEntries<StreamType> getEntries() {
            return $ENTRIES;
        }

        public static StreamType[] values() {
            return (StreamType[]) $VALUES.clone();
        }

        static {
            StreamType streamType = new StreamType("AUDIO", 0);
            AUDIO = streamType;
            StreamType streamType2 = new StreamType("VIDEO", 1);
            VIDEO = streamType2;
            StreamType streamType3 = new StreamType("AUDIO_VIDEO", 2);
            AUDIO_VIDEO = streamType3;
            StreamType[] streamTypeArr = {streamType, streamType2, streamType3};
            $VALUES = streamTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(streamTypeArr);
        }

        public static StreamType valueOf(String str) {
            return (StreamType) Enum.valueOf(StreamType.class, str);
        }

        public StreamType(String str, int i) {
        }
    }
}
