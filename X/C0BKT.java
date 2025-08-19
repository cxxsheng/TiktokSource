package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.PlayQueueCellView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKT, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BKT<T> extends RecyclerView.Adapter<C0BKV> {
    public final List<T> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C0BKT() {
        List<T> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.a = listSynchronizedList;
    }

    public final T getItem(int i) {
        if (i >= 0 && i < this.a.size()) {
            return this.a.get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View playQueueCellView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    playQueueCellView = new PlayQueueCellView(context);
                } else {
                    playQueueCellView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d244a, parent, false);
                    Intrinsics.checkNotNullExpressionValue(playQueueCellView, "inflate(...)");
                }
            } else {
                playQueueCellView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2449, parent, false);
                if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playQueueCellView, R.id._4pw_res_0x7f0ac727)).setText(R.string.__res_0x7f11574a);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playQueueCellView, R.id._4pv_res_0x7f0ac726)).setText(R.string.__res_0x7f115749);
                }
                Intrinsics.checkNotNull(playQueueCellView);
            }
        } else {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            playQueueCellView = new PlayQueueCellView(context2);
        }
        return new C0BKV(playQueueCellView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        C2194521Anv c2194521Anv;
        C0BKV holder = (C0BKV) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (getItem(i) != null) {
            View view = holder.a;
            C0BKU c0bku = (C0BKU) this;
            Intrinsics.checkNotNullParameter(view, "view");
            if (view instanceof PlayQueueCellView) {
                Object item = c0bku.getItem(i);
                if ((item instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) item) != null) {
                    PlayQueueCellView.PlayStatus playStatus = c0bku.b.getPlayStatus(c2194521Anv);
                    boolean deleteEnable = c0bku.b.getDeleteEnable(c2194521Anv);
                    MDPlayQueueDialog mDPlayQueueDialog = c0bku.b;
                    PlayQueueCellView playQueueCellView = (PlayQueueCellView) view;
                    playQueueCellView.getClass();
                    Intrinsics.checkNotNullParameter(playStatus, "playStatus");
                    playQueueCellView.h = c2194521Anv;
                    TextView textView = playQueueCellView.b;
                    if (textView != null) {
                        textView.setText(c2194521Anv.getSongName());
                    }
                    String str = c2194521Anv.LJIIIIZZ;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    if (str.length() == 0) {
                        String str3 = c2194521Anv.LJIIIZ;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        str = str2;
                    }
                    TextView textView2 = playQueueCellView.c;
                    if (textView2 != null) {
                        String string = playQueueCellView.getResources().getString(R.string.__res_0x7f115745);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str4 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                        textView2.setText(str4);
                    }
                    playQueueCellView.D1(playStatus);
                    if (!deleteEnable) {
                        View view2 = playQueueCellView.d;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    } else {
                        View view3 = playQueueCellView.d;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                    }
                    playQueueCellView.setTrackActionListener(mDPlayQueueDialog);
                }
            }
        }
    }
}
