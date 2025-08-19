package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2430809Xr;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IHotGatherMessage extends FlexModel<IHotGatherMessage>, ILiveMessage {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getChatContentType();

    String getContent();

    long getDuration();

    Map<String, String> getExtra();

    C2430809Xr getHighlightAreaPriorityConfig();

    List<String> getHotList();

    List<Long> getNum();

    IText getRtfContent();

    long getSequenceId();

    List<Long> getShowDuration();

    String getTitle();

    void setChatContentType(long j);

    void setContent(String str);

    void setDuration(long j);

    void setExtra(Map<String, String> map);

    void setHighlightAreaPriorityConfig(C2430809Xr c2430809Xr);

    void setHotList(List<String> list);

    void setNum(List<Long> list);

    void setRtfContent(IText iText);

    void setSequenceId(long j);

    void setShowDuration(List<Long> list);

    void setTitle(String str);

    /* loaded from: classes51.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247917yk LJIIIZ;
        public static final C21247917yk LJIIJ;
        public static final C21247917yk LJIIJJI;
        public static final C21247917yk LJIIL;
        public static final C21247817yj LJIILIIL;

        public static C21247817yj LIZ() {
            return LJIILIIL;
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
            LIZJ = c21247917yk2;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("num", 4, new C1607280rop(c0a2z), null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("duration", 5, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("show_duration", 6, new C1607280rop(c0a2z), null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("sequence_id", 7, c0a2z, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("hot_list", 8, new C1607280rop(c260390A2g), null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("rtf_content", 9, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(262));
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("chat_content_type", 10, c0a2z, null);
            LJIIIZ = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk(MiPushMessage.KEY_EXTRA, CameraPositionSearchWaitTime.DEFAULT, new C1607300ror(c260390A2g, c260390A2g), null);
            LJIIJ = c21247917yk10;
            C21247917yk c21247917yk11 = new C21247917yk("highlight_area_priority_config", 11, new C21247617yh("webcast.data.HighlightAreaPriorityConfig"), AFLambdaS301S0000000_5.get$arr$(261));
            LJIIJJI = c21247917yk11;
            C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(260));
            LJIIL = c21247917yk12;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk12, c21247917yk11, c21247917yk3, c21247917yk8, c21247917yk10, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk7, c21247917yk2, c21247917yk9};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IHotGatherMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.HotChatMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 12);
            LJIILIIL = new C21247817yj(IHotGatherMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
