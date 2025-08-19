package X;

import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831620Wd3 {
    public static void LIZ(final InterfaceC831630Wd4 config, InterfaceC830340Waz data, final ConfigContentBean configBean) {
        int region;
        float fFloatValue;
        int iIntValue;
        Integer num;
        int fontSize;
        Object next;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(configBean, "configBean");
        config.getCommonConfig().LIZ(configBean.getOpacity() / 100.0f);
        if (Intrinsics.areEqual(config.getKey(), "landscape")) {
            region = configBean.getLandScapeRegion();
        } else {
            region = configBean.getRegion();
        }
        int i = region - 1;
        Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(data.LJI(), i);
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = data.LJI().get(data.LJJIJ()).floatValue();
        }
        if (fFloatValue > 0.0f) {
            config.LJ().LIZ(fFloatValue);
        } else {
            C0X8U c0x8uLJ = config.LJ();
            List<Integer> listLJJIII = data.LJJIII();
            if (listLJJIII != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLJJIII, i)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            c0x8uLJ.LIZIZ(iIntValue);
            config.LJ().LIZJ(configBean.getRegionFromDefault());
            config.LJ().LIZ(0.0f);
        }
        Integer numLIZ = C08XM.LIZ();
        if (numLIZ != null) {
            fontSize = numLIZ.intValue();
        } else {
            fontSize = configBean.getFontSize();
        }
        Iterator<T> it = data.LJIL().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Number) ((Triple) next).getFirst()).intValue() == fontSize) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Triple<Integer, Float, String> triple = (Triple) next;
        if (triple == null) {
            triple = data.LJIL().get(data.LJIIIZ());
        }
        config.LLJI().LIZ(triple.getSecond().floatValue());
        Pair<Long, String> pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(data.LJIJJLI(), configBean.getSpeed() - 1);
        if (pair == null) {
            pair = data.LJIJJLI().get(data.LJII());
        }
        config.LJ().LJ(pair.getFirst().longValue());
        if (!Intrinsics.areEqual(config.LIZJ().getValue(), Boolean.valueOf(configBean.getSmartModeSwitch()))) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0Wd5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    config.LIZJ().setValue(Boolean.valueOf(configBean.getSmartModeSwitch()));
                }
            });
        }
        if (!Intrinsics.areEqual(config.LJII().getValue(), Boolean.valueOf(configBean.getSwitch()))) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0Wd6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    config.LJII().setValue(Boolean.valueOf(configBean.getSwitch()));
                }
            });
        }
        config.LJI().postValue(Integer.valueOf(configBean.getSourceFrom().ordinal()));
        config.LIZLLL().LIZIZ(configBean.getBlockingWordsSwitch());
        config.LIZLLL().LIZ(DanmakuConfigSaveUtil.LJ);
    }
}
