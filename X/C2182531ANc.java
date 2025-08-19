package X;

import Y.ARunnableS177S0200000_46;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* renamed from: X.1ANc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182531ANc implements IFetchEffectChannelListener {
    public final /* synthetic */ C2182511ANa LIZ;

    public C2182531ANc(C2182511ANa c2182511ANa) {
        this.LIZ = c2182511ANa;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) throws Resources.NotFoundException {
        C2182521ANb c2182521ANb;
        this.LIZ.LJIL(false);
        ArrayList arrayList = new ArrayList();
        boolean zLJ = this.LIZ.LJ(arrayList);
        this.LIZ.LIZIZ(arrayList);
        this.LIZ.LJJIJIIJI.setData(arrayList);
        C2182511ANa c2182511ANa = this.LIZ;
        c2182511ANa.LJIJI.setAdapter(c2182511ANa.LJJIJIIJI);
        C2182511ANa c2182511ANa2 = this.LIZ;
        c2182511ANa2.getClass();
        if (zLJ && arrayList.size() == 1 && (c2182521ANb = c2182511ANa2.LJJJJZI) != null) {
            c2182521ANb.onPageSelected(0);
        }
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11853d, this.LIZ.LJJIJIL);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uniformFetchList fail : ");
        sb.append(exceptionResult.toString());
        C1G59.LJII(c1776250wDM, "EffectHelper", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) throws Resources.NotFoundException {
        C2182521ANb c2182521ANb;
        String key;
        EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
        List<EffectCategoryResponse> categoryResponseList = effectChannelResponse2.getCategoryResponseList();
        boolean zLJ = this.LIZ.LJ(categoryResponseList);
        C2182511ANa c2182511ANa = this.LIZ;
        c2182511ANa.getClass();
        if (categoryResponseList != null && !categoryResponseList.isEmpty()) {
            Iterator<EffectCategoryResponse> it = categoryResponseList.iterator();
            while (it.hasNext()) {
                EffectCategoryResponse next = it.next();
                if (next != null && c2182511ANa.LIZ.getSmartVideoType() != -1 && (key = next.getKey()) != null && StringsKt__StringsJVMKt.startsWith$default(key, "screen", false, 2, null)) {
                    it.remove();
                }
            }
        }
        this.LIZ.LIZIZ(categoryResponseList);
        this.LIZ.LJJIJIIJI.setData(categoryResponseList);
        C2182511ANa c2182511ANa2 = this.LIZ;
        c2182511ANa2.LJIJI.setAdapter(c2182511ANa2.LJJIJIIJI);
        if (!effectChannelResponse2.getCategoryResponseList().isEmpty()) {
            this.LIZ.LJJJIL = effectChannelResponse2.getCategoryResponseList().get(0).getName();
            this.LIZ.LJIJJ(null, C0S20.LIZ(effectChannelResponse2.getCategoryResponseList().get(0).getKey()), false);
        }
        C2182511ANa c2182511ANa3 = this.LIZ;
        c2182511ANa3.getClass();
        if (zLJ && categoryResponseList != null && categoryResponseList.size() == 1 && (c2182521ANb = c2182511ANa3.LJJJJZI) != null) {
            c2182521ANb.onPageSelected(0);
        }
        TimonTransmit.android_view_View_postDelayed(this.LIZ.LJIJI, new ARunnableS177S0200000_46(this, effectChannelResponse2, 3), 100L);
        this.LIZ.LJIL(false);
    }
}
