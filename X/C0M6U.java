package X;

import android.database.Cursor;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;

/* renamed from: X.0M6U, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0M6U extends C0M6T<RecyclerView.ViewHolder> implements C0QZK {
    public final RecyclerView d;
    public int e;
    public final MediaChooseViewModel2 f;
    public int g;
    public FragmentManager h;
    public InterfaceC560750LsE i;

    @Override // X.C0M6T
    public final int LLLLJI(Cursor cursor) {
        if (C0M6X.LIZ(cursor.getString(this.g))) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof MediaChooseViewHolder2) {
            ((MediaChooseViewHolder2) viewHolder).onAttachedToWindow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof MediaChooseViewHolder2) {
            MediaChooseViewHolder2 mediaChooseViewHolder2 = (MediaChooseViewHolder2) viewHolder;
            mediaChooseViewHolder2.a.ul1().removeObserver(mediaChooseViewHolder2.o);
        }
    }

    @Override // X.C0QZK
    public final CharSequence LJIIL(int i) {
        try {
            LLLLLIL(LLLLIL(i));
            return C0QXT.LIZ(this.f.pl1(this.a).getDate() * 1000, C1740710vI2.LIZJ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.alb19", "gsec3te", "java/lang/Exception", ProfileManager.VERSION);
            MediaChooseHelper.LIZIZ("getSectionText error " + e);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    @Override // X.C0M6T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLL(android.database.Cursor r13) {
        /*
            r12 = this;
            java.lang.String r0 = "_id"
            r7 = r13
            int r0 = r7.getColumnIndexOrThrow(r0)
            r12.b = r0
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r2 = "mime_type"
            if (r0 != 0) goto L71
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L71
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = -1495317483(0xffffffffa6df4415, float:-1.5492187E-15)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L60
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5d:
            r12.g = r0
            return
        L60:
            int r0 = r7.getColumnIndex(r2)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L5d
        L71:
            int r0 = r7.getColumnIndex(r2)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M6U.LLLLL(android.database.Cursor):void");
    }

    public C0M6U(MediaChooseViewModel2 mediaChooseViewModel2, ImFastScrollRecyclerView imFastScrollRecyclerView) {
        this.f = mediaChooseViewModel2;
        this.d = imFastScrollRecyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        MediaChooseViewHolder2 mediaChooseViewHolder2LIZ;
        if (i == 1) {
            int i2 = C560480Lrn.q;
            mediaChooseViewHolder2LIZ = C560500Lrp.LIZ(viewGroup, this.f);
        } else {
            int i3 = C560470Lrm.r;
            mediaChooseViewHolder2LIZ = C560490Lro.LIZ(viewGroup, this.f, this.h);
        }
        mediaChooseViewHolder2LIZ.j = this.i;
        return mediaChooseViewHolder2LIZ;
    }

    @Override // X.C0M6T
    public final void LLLLLILLIL(RecyclerView.ViewHolder viewHolder, Cursor cursor, int i) {
        if (viewHolder instanceof MediaChooseViewHolder2) {
            if (this.e <= 0) {
                this.e = this.d.getMeasuredWidth() / 4;
            }
            MediaModel mediaModelPl1 = this.f.pl1(cursor);
            MediaChooseViewHolder2 mediaChooseViewHolder2 = (MediaChooseViewHolder2) viewHolder;
            mediaChooseViewHolder2.getClass();
            mediaChooseViewHolder2.f10534m = this;
            int i2 = this.e;
            mediaChooseViewHolder2.l2(mediaModelPl1, i2, i2, cursor, i);
        }
    }
}
