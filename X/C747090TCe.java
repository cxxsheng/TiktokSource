package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingHolderType;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747090TCe extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C746740TAv> a;
    public final boolean b;
    public final BaseShortVideoContext c;
    public final InterfaceC747050TCa d;
    public final FragmentActivity e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        switch (C746700TAr.LIZ[this.a.get(i).LIZ.ordinal()]) {
            case 1:
                return PublishSettingHolderType.ALLOW_DOWNLOAD_VIEW_HOLDER.ordinal();
            case 2:
                return PublishSettingHolderType.PAID_TO_WATCH_HOLDER.ordinal();
            case 3:
                return PublishSettingHolderType.DUET_VIEW_HOLDER.ordinal();
            case 4:
                return PublishSettingHolderType.SHARE_TO_DAILY_HOLDER.ordinal();
            case 5:
                return PublishSettingHolderType.SELF_VIDEO_SAVE_WATERMARK_HOLDER.ordinal();
            case 6:
                return PublishSettingHolderType.SAVE_LOCAL_HOLDER.ordinal();
            case 7:
                return PublishSettingHolderType.PUBLICATION_EXAMINE_HOLDER.ordinal();
            case 8:
                return PublishSettingHolderType.COMMENT_HOLDER.ordinal();
            case 9:
                return PublishSettingHolderType.CHAPTER_HOLDER.ordinal();
            case 10:
                return PublishSettingHolderType.USER_AUTONOMY_STATEMENT_HOLDER.ordinal();
            case 11:
                return PublishSettingHolderType.DANMAKU_HOLDER.ordinal();
            default:
                return PublishSettingHolderType.CHECK_VIEW_HOLDER.ordinal();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        BaseShortVideoContext baseShortVideoContext;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.b && (baseShortVideoContext = this.c) != null && VideoPublishEditModelExtKt.LJIIIIZZ(baseShortVideoContext)) {
            Iterator<C746740TAv> it = this.a.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (it.next().LIZ == PublishSettingType.COMMENT) {
                    break;
                }
                i2++;
            }
            i2 = -1;
        } else {
            Iterator<C746740TAv> it2 = this.a.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (it2.next().LIZ == PublishSettingType.ALLOW_DOWNLOAD) {
                    break;
                }
                i2++;
            }
            i2 = -1;
        }
        C747180TCn c747180TCn = new C747180TCn(i2);
        if (i == PublishSettingHolderType.DUET_VIEW_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C747170TCm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c747180TCn);
        }
        if (i == PublishSettingHolderType.SHARE_TO_DAILY_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C747140TCj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, c747180TCn);
        }
        if (i == PublishSettingHolderType.ALLOW_DOWNLOAD_VIEW_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C747080TCd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, c747180TCn);
        }
        if (i == PublishSettingHolderType.PAID_TO_WATCH_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            return new C747100TCf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, c747180TCn);
        }
        if (i == PublishSettingHolderType.SELF_VIDEO_SAVE_WATERMARK_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            return new C747070TCc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, c747180TCn);
        }
        if (i == PublishSettingHolderType.PUBLICATION_EXAMINE_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
            return new C747130TCi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, this.b, c747180TCn);
        }
        if (i == PublishSettingHolderType.COMMENT_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
            return new C747150TCk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, c747180TCn);
        }
        if (i == PublishSettingHolderType.CHAPTER_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            FragmentActivity fragmentActivity = this.e;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
            return new C747110TCg(fragmentActivity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, this.b, c747180TCn);
        }
        if (i == PublishSettingHolderType.USER_AUTONOMY_STATEMENT_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            FragmentActivity fragmentActivity2 = this.e;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9);
            return new C747120TCh(fragmentActivity2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9, c747180TCn);
        }
        if (i == PublishSettingHolderType.DANMAKU_HOLDER.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10);
            return new C747160TCl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10, c747180TCn);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bfd, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11);
        return new C747060TCb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11, i, c747180TCn);
    }

    /* JADX WARN: Removed duplicated region for block: B:311:0x0685  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) {
        /*
            Method dump skipped, instructions count: 1673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C747090TCe.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C747090TCe(List data, boolean z, BaseShortVideoContext baseShortVideoContext, InterfaceC747050TCa interfaceC747050TCa, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = z;
        this.c = baseShortVideoContext;
        this.d = interfaceC747050TCa;
        this.e = fragmentActivity;
    }
}
