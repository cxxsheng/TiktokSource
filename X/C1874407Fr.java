package X;

import Y.ACListenerS5S0300000_3;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.business.depend.share.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07Fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1874407Fr extends RecyclerView.Adapter<C1874507Fs> {
    public final Context a;
    public final List<ConversationCoreInfo> b;
    public InterfaceC1874207Fp c;
    public final Set<String> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1874407Fr(Context context, List<? extends ConversationCoreInfo> data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = context;
        this.b = data;
        this.d = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getApplicationContext()), R.layout.__res_0x7f0d3ca2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1874507Fs(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1874507Fs holder = (C1874507Fs) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i2 = 0;
        if (i >= 0 && i < this.b.size() && holder.a != null) {
            final ConversationCoreInfo conversationCoreInfo = this.b.get(i);
            if (TextUtils.isEmpty(conversationCoreInfo.avatarUrl)) {
                ImageUtil.LJIILL(holder.a, R.drawable.__res_0x7f086d28, -1, -1);
            } else if (holder.a.getTag(R.id._1ef_res_0x7f0ab273) == null || !Intrinsics.areEqual(holder.a.getTag(R.id._1ef_res_0x7f0ab273), conversationCoreInfo.avatarUrl)) {
                holder.a.setTag(R.id._1ef_res_0x7f0ab273, conversationCoreInfo.avatarUrl);
                HSImageView hSImageView = holder.a;
                ImageModel imageModel = new ImageModel();
                ArrayList arrayList = new ArrayList();
                arrayList.add(conversationCoreInfo.avatarUrl);
                imageModel.mUrls = arrayList;
                imageModel.setUri(conversationCoreInfo.avatarUrl);
                ImageLoader.LJFF(hSImageView, imageModel);
            }
            final TextView textView = holder.b;
            textView.setText(conversationCoreInfo.name + '(' + conversationCoreInfo.memberCount + ')');
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.07Fu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strRelease;
                    if (textView.getLayout() == null || conversationCoreInfo == null) {
                        return;
                    }
                    TextView textView2 = textView;
                    C1874407Fr c1874407Fr = this;
                    int iLIZIZ = (int) C1621630sBy.LIZIZ(58.0f);
                    int lineStart = textView.getLayout().getLineStart(1);
                    int lineEnd = textView.getLayout().getLineEnd(1);
                    TextPaint paint = textView.getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('(');
                    sb.append(conversationCoreInfo.memberCount);
                    sb.append(')');
                    String strRelease2 = StringBuilderCache.release(sb);
                    String name = conversationCoreInfo.name;
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    c1874407Fr.getClass();
                    if (name.length() != 0 && strRelease2.length() != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(name);
                        sb2.append(strRelease2);
                        strRelease = StringBuilderCache.release(sb2);
                        int length = strRelease.length();
                        if (lineEnd < length && lineStart < length && lineStart < name.length()) {
                            StringBuilder sb3 = new StringBuilder();
                            String strSubstring = name.substring(lineStart);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("...");
                            sb4.append(strRelease2);
                            float fMeasureText = iLIZIZ - paint.measureText(StringBuilderCache.release(sb4));
                            for (int i3 = 0; paint.measureText(sb3.toString()) < fMeasureText && i3 >= 0 && i3 < strSubstring.length(); i3++) {
                                sb3.append(strSubstring.charAt(i3));
                            }
                            if (paint.measureText(sb3.toString()) >= fMeasureText) {
                                sb3.deleteCharAt(sb3.length() - 1);
                            }
                            if (sb3.length() != strSubstring.length()) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("...");
                                sb5.append(strRelease2);
                                strRelease2 = StringBuilderCache.release(sb5);
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            String strSubstring2 = name.substring(0, lineStart);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            sb6.append(strSubstring2);
                            sb6.append((Object) sb3);
                            sb6.append(strRelease2);
                            strRelease = StringBuilderCache.release(sb6);
                        }
                    } else {
                        strRelease = "";
                    }
                    textView2.setText(strRelease);
                }
            });
            boolean z = conversationCoreInfo.isChosen;
            ImageView imageView = holder.d;
            if (!z) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.c, new ACListenerS5S0300000_3(conversationCoreInfo, this, holder, 28));
        }
    }
}
