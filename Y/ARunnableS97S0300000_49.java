package Y;

import X.C1161304Zk;
import X.C1161404Zl;
import X.C2266591Dgs;
import X.C2266651Dgy;
import X.C2266931DhQ;
import X.C2292761Ehz;
import X.C2292791Ei2;
import X.C2292891EiC;
import X.C2536209q1;
import X.InterfaceC282640Avj;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.xelement.markdown.MarkdownLinkExposureUI;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.bytedance.xelement.markdown.MarkdownUI;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class ARunnableS97S0300000_49 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void run$1(ARunnableS97S0300000_49 aRunnableS97S0300000_49) {
        MarkdownUI.lambda$getParseResult$1((MarkdownShadowNode) aRunnableS97S0300000_49.l0, (ReadableArray) aRunnableS97S0300000_49.l1, (Callback) aRunnableS97S0300000_49.l2);
    }

    public static final void run$3(ARunnableS97S0300000_49 aRunnableS97S0300000_49) {
        PlatformMessageHelper.LIZJ((PlatformMessageHelper) aRunnableS97S0300000_49.l0, (Room) aRunnableS97S0300000_49.l1, (C2536209q1) aRunnableS97S0300000_49.l2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS97S0300000_49 aRunnableS97S0300000_49) {
        InterfaceC282640Avj interfaceC282640Avj;
        C2266591Dgs c2266591Dgs = (C2266591Dgs) aRunnableS97S0300000_49.l0;
        C2266651Dgy c2266651Dgy = (C2266651Dgy) aRunnableS97S0300000_49.l1;
        C1161304Zk c1161304Zk = (C1161304Zk) aRunnableS97S0300000_49.l2;
        c2266591Dgs.getClass();
        C2266931DhQ c2266931DhQ = c2266651Dgy.LJFF;
        if (c2266931DhQ != null) {
            if (c1161304Zk == null || (interfaceC282640Avj = ((C1161404Zl) c1161304Zk).LJIJJLI) == null) {
                interfaceC282640Avj = null;
            }
            c2266931DhQ.LIZ();
            C2266591Dgs.LIZ(c1161304Zk, c2266651Dgy, true);
            if (interfaceC282640Avj.getRealAction().getCurrentFragment() != null) {
                interfaceC282640Avj.getRealAction().getCurrentFragment().getRealAction().resetSmoothDoubleRenderSurface();
            }
        }
    }

    public static final void run$2(ARunnableS97S0300000_49 aRunnableS97S0300000_49) {
        int iTypewriterStepToChar;
        C2292761Ehz c2292761Ehz = (C2292761Ehz) aRunnableS97S0300000_49.l0;
        MarkdownUI markdownUI = (MarkdownUI) aRunnableS97S0300000_49.l1;
        Object obj = aRunnableS97S0300000_49.l2;
        c2292761Ehz.getClass();
        c2292761Ehz.b = new WeakReference<>(markdownUI);
        C2292791Ei2 c2292791Ei2 = (C2292791Ei2) obj;
        c2292761Ehz.a = c2292791Ei2;
        c2292791Ei2.LIZLLL.a = c2292761Ehz;
        if (c2292791Ei2.LIZIZ == 0) {
            iTypewriterStepToChar = c2292791Ei2.LIZ.getPageCharCount();
        } else {
            iTypewriterStepToChar = c2292791Ei2.LIZ.typewriterStepToChar(c2292791Ei2.LIZJ);
        }
        c2292761Ehz.A = iTypewriterStepToChar;
        LynxBaseUI lynxBaseUI = c2292761Ehz.b.get();
        if (lynxBaseUI != null) {
            lynxBaseUI.removeChildrenExposureUI();
            HashMap<String, C2292891EiC> map = c2292761Ehz.a.LJIIIIZZ;
            if (map != null && !map.isEmpty()) {
                for (String str : c2292761Ehz.a.LJIIIIZZ.keySet()) {
                    MarkdownLinkExposureUI markdownLinkExposureUI = new MarkdownLinkExposureUI(lynxBaseUI.getLynxContext(), c2292761Ehz.a.LJIIIIZZ.get(str), str);
                    lynxBaseUI.insertChild(markdownLinkExposureUI, lynxBaseUI.getChildren().size());
                    LynxContext lynxContext = lynxBaseUI.getLynxContext();
                    JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                    javaOnlyMap.put("url", markdownLinkExposureUI.b.LIZ);
                    javaOnlyMap.put(MiPushMessage.KEY_CONTENT, markdownLinkExposureUI.b.LIZIZ);
                    JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                    Boolean bool = Boolean.TRUE;
                    javaOnlyMap2.put("sendCustom", bool);
                    javaOnlyMap2.put("specifyTarget", bool);
                    javaOnlyMap2.put("bindEventName", "childrenexpose");
                    lynxContext.addUIToExposedMap(markdownLinkExposureUI, str, javaOnlyMap, javaOnlyMap2);
                }
            }
        }
        if (c2292761Ehz.v) {
            c2292761Ehz.clearSelection();
        } else {
            c2292761Ehz.q = -1;
            c2292761Ehz.p = -1;
            c2292761Ehz.o = -1;
            c2292761Ehz.n = -1;
            c2292761Ehz.w = false;
            c2292761Ehz.y = false;
            c2292761Ehz.x = false;
            c2292761Ehz.v = false;
            c2292761Ehz.r.set(-1.0f, -1.0f);
            c2292761Ehz.s.set(-1.0f, -1.0f);
        }
        c2292761Ehz.invalidate();
    }

    public ARunnableS97S0300000_49(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
