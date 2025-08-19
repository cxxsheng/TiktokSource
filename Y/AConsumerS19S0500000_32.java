package Y;

import X.C1638970sdw;
import X.C1639090se8;
import X.C1639810sfI;
import X.C1640740sgn;
import X.InterfaceC1639040se3;
import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.VideoGiftView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import io.reactivex.functions.Consumer;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class AConsumerS19S0500000_32 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS19S0500000_32 aConsumerS19S0500000_32, Object obj) throws JSONException {
        VideoGiftView videoGiftView = (VideoGiftView) aConsumerS19S0500000_32.l0;
        List<MaskSrc> list = (List) aConsumerS19S0500000_32.l1;
        C1638970sdw c1638970sdw = (C1638970sdw) aConsumerS19S0500000_32.l2;
        EffectMessage effectMessage = (EffectMessage) aConsumerS19S0500000_32.l3;
        C1639810sfI c1639810sfI = (C1639810sfI) aConsumerS19S0500000_32.l4;
        videoGiftView.getClass();
        MaskSrc maskSrc = new MaskSrc();
        maskSrc.setName(c1638970sdw.LIZ);
        maskSrc.setType(1);
        maskSrc.setBitmap(((Bitmap) obj).copy(Bitmap.Config.ARGB_8888, true));
        list.add(maskSrc);
        if (list.size() == effectMessage.q.LIZ.size() + effectMessage.q.LIZIZ.size()) {
            InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
            Long lValueOf = Long.valueOf(effectMessage.a);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start with avatarInfo mGiftPlayerLifecycleController.start ");
            sb.append(effectMessage.d);
            interfaceC1639040se3.LIZJ(lValueOf, StringBuilderCache.release(sb), new AObjectS125S0000000_32(2));
            videoGiftView.h.LIZIZ(effectMessage.d, effectMessage.a, effectMessage.l, effectMessage.b, list, c1639810sfI, effectMessage.y, effectMessage);
            if (c1639810sfI != null && c1639810sfI.LIZJ) {
                VideoGiftView.LIZIZ(effectMessage);
            }
        }
    }

    public static final void accept$1(AConsumerS19S0500000_32 aConsumerS19S0500000_32, Object obj) throws JSONException {
        VideoGiftView videoGiftView = (VideoGiftView) aConsumerS19S0500000_32.l0;
        EffectMessage effectMessage = (EffectMessage) aConsumerS19S0500000_32.l1;
        C1638970sdw c1638970sdw = (C1638970sdw) aConsumerS19S0500000_32.l2;
        List<MaskSrc> list = (List) aConsumerS19S0500000_32.l3;
        C1639810sfI c1639810sfI = (C1639810sfI) aConsumerS19S0500000_32.l4;
        videoGiftView.getClass();
        long j = effectMessage.l;
        IImageModel iImageModel = c1638970sdw.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        C1640740sgn c1640740sgn = C1640740sgn.LIZ;
        if (iImageModel != null) {
            C1640740sgn.LJIJJ(jSONObject, "user_avatar_image", iImageModel);
        }
        C1640740sgn.LJIJJ(jSONObject, "gift_id", Long.valueOf(j));
        c1640740sgn.LJIILL("ttlive_user_avatar_load_failed", jSONObject);
        MaskSrc maskSrc = new MaskSrc();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1638970sdw.LIZ);
        sb.append("fail");
        maskSrc.setName(StringBuilderCache.release(sb));
        maskSrc.setType(0);
        maskSrc.setText("default");
        list.add(maskSrc);
        if (list.size() == effectMessage.q.LIZ.size() + effectMessage.q.LIZIZ.size()) {
            InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
            Long lValueOf = Long.valueOf(effectMessage.a);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start with avatarInfo fail,just mGiftPlayerLifecycleController.start ");
            sb2.append(effectMessage.d);
            interfaceC1639040se3.LIZJ(lValueOf, StringBuilderCache.release(sb2), new AObjectS125S0000000_32(3));
            videoGiftView.h.LIZIZ(effectMessage.d, effectMessage.a, effectMessage.l, effectMessage.b, list, c1639810sfI, effectMessage.y, effectMessage);
            if (c1639810sfI != null && c1639810sfI.LIZJ) {
                VideoGiftView.LIZIZ(effectMessage);
            }
        }
    }

    public AConsumerS19S0500000_32(EffectMessage effectMessage, C1638970sdw c1638970sdw, VideoGiftView videoGiftView, C1639810sfI c1639810sfI, List list, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = videoGiftView;
            this.l1 = effectMessage;
            this.l2 = c1638970sdw;
            this.l3 = list;
            this.l4 = c1639810sfI;
            return;
        }
        this.l0 = videoGiftView;
        this.l1 = list;
        this.l2 = c1638970sdw;
        this.l3 = effectMessage;
        this.l4 = c1639810sfI;
    }
}
