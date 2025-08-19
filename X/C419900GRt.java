package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.AiPortraitCellEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419900GRt extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final boolean b;
    public final InterfaceC419370GPs c;
    public int d;
    public final List<C419350GPq> e;
    public String f;
    public int g;
    public RecyclerView h;
    public boolean i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i;
        int size = ((ArrayList) this.e).size();
        if (this.d <= 0 && !this.i) {
            i = 1;
        } else {
            i = 0;
        }
        return size + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Integer numValueOf;
        if (((ArrayList) this.e).size() == i && this.d <= 0) {
            return AiPortraitCellEnum.TYPE_FOOT.getValue();
        }
        C419350GPq c419350GPq = (C419350GPq) ((ArrayList) this.e).get(i);
        if (i < ((ArrayList) this.e).size() && c419350GPq.LIZJ != AiPortraitCellEnum.TYPE_ADD) {
            AiPortraitModelStruct aiPortraitModelStruct = c419350GPq.LIZ;
            if (aiPortraitModelStruct != null) {
                numValueOf = Integer.valueOf(aiPortraitModelStruct.getTaskStatusImpl());
            } else {
                numValueOf = null;
            }
            int value = AiPortraitTaskStatusEnum.AiPortraitFailed.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                return AiPortraitCellEnum.TYPE_RETRY.getValue();
            }
            int value2 = AiPortraitTaskStatusEnum.AiPortraitRunning.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                return AiPortraitCellEnum.TYPE_PORTRAIT_LOADING.getValue();
            }
            return AiPortraitCellEnum.TYPE_PORTRAIT_FINISHED.getValue();
        }
        AiPortraitCellEnum aiPortraitCellEnum = c419350GPq.LIZJ;
        AiPortraitCellEnum aiPortraitCellEnum2 = AiPortraitCellEnum.TYPE_ADD;
        if (aiPortraitCellEnum == aiPortraitCellEnum2) {
            return aiPortraitCellEnum2.getValue();
        }
        return -1;
    }

    public static void LLLLIL(Context context, View view) {
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        int iLIZ = (displayMetrics.widthPixels - C427150GiE.LIZ(48.0d)) / 2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iLIZ;
            layoutParams.height = iLIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == AiPortraitCellEnum.TYPE_PORTRAIT_FINISHED.getValue()) {
            if (this.i) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ef0, parent, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2001, parent, false);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            return new C419910GRu(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        }
        if (i == AiPortraitCellEnum.TYPE_PORTRAIT_LOADING.getValue()) {
            if (this.i) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ef1, parent, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2002, parent, false);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C419920GRv(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        if (i == AiPortraitCellEnum.TYPE_RETRY.getValue()) {
            if (this.i) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ef2, parent, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2004, parent, false);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C419930GRw(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        if (i == AiPortraitCellEnum.TYPE_ADD.getValue()) {
            if (this.i) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1eef, parent, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ffe, parent, false);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C419940GRx(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == AiPortraitCellEnum.TYPE_FOOT.getValue()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2000, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5) { // from class: X.0GRy
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "itemView");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2001, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
        return new C419910GRu(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0282 A[PHI: r1
      0x0282: PHI (r1v19 java.lang.String) = (r1v18 java.lang.String), (r1v36 java.lang.String) binds: [B:104:0x027e, B:57:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0322 A[PHI: r3
      0x0322: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String), (r3v4 java.lang.String) binds: [B:113:0x02b7, B:115:0x02c5, B:129:0x031c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014a A[PHI: r3
      0x014a: PHI (r3v7 java.lang.String) = (r3v0 java.lang.String), (r3v12 java.lang.String) binds: [B:46:0x0146, B:10:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026b  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r17, int r18) {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C419900GRt.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C419900GRt(Context context, boolean z, InterfaceC419370GPs listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = context;
        this.b = z;
        this.c = listener;
        this.d = -1;
        this.e = new ArrayList();
        this.f = C0GJP.LIZIZ();
        this.g = -1;
    }
}
