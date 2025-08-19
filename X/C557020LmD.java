package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatFileViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0LmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557020LmD extends BaseAdapter<FileContent> {
    public Function1<? super FileContent, Unit> x;
    public String y;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ChatFileViewHolder(parent);
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ChatFileViewHolder chatFileViewHolder;
        int iLIZJ;
        int i2;
        String name;
        List<T> list = this.mItems;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        FileContent fileContent = (FileContent) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (fileContent == null) {
            return;
        }
        String string = null;
        if ((viewHolder instanceof ChatFileViewHolder) && (chatFileViewHolder = (ChatFileViewHolder) viewHolder) != null) {
            ChatFileViewHolder chatFileViewHolder2 = (ChatFileViewHolder) viewHolder;
            chatFileViewHolder2.f = this.y;
            chatFileViewHolder2.g = this.x;
            View itemView = chatFileViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(chatFileViewHolder, fileContent, 677));
            Object value = chatFileViewHolder.a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            AppCompatImageView appCompatImageView = (AppCompatImageView) value;
            if (fileContent.isFileBanned()) {
                iLIZJ = R.drawable.im_ic_file_warning;
            } else {
                iLIZJ = C0L1D.LIZJ(fileContent);
            }
            appCompatImageView.setImageResource(iLIZJ);
            Object value2 = chatFileViewHolder.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            TextView textView = (TextView) value2;
            Object value3 = chatFileViewHolder.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            Resources resources = ((View) value3).getContext().getResources();
            if (fileContent.isFileBanned()) {
                i2 = R.color.__res_0x7f060198;
            } else {
                i2 = R.color.TextPrimary;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
            Object value4 = chatFileViewHolder.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            TextView textView2 = (TextView) value4;
            String newCreateTimeDescriptionForSessionListVXStyle = "";
            if (fileContent.isFileBanned()) {
                name = C817760Vvn.LJFF(R.string.__res_0x7f113d9b);
            } else {
                name = fileContent.getName();
                if (name == null) {
                    name = "";
                }
            }
            textView2.setText(name);
            Object value5 = chatFileViewHolder.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            long jLongValue = 0;
            ((TextView) value5).setText(C0L1D.LIZLLL(RangesKt___RangesKt.coerceAtLeast(fileContent.getFileSize(), 0L)));
            if (fileContent.getCreatorUid() == null) {
                chatFileViewHolder.h2().setVisibility(8);
                return;
            }
            Long createTime = fileContent.getCreateTime();
            if (createTime != null && createTime.longValue() > 0) {
                Context context = chatFileViewHolder.h2().getContext();
                Long createTime2 = fileContent.getCreateTime();
                if (createTime2 != null) {
                    jLongValue = createTime2.longValue();
                }
                newCreateTimeDescriptionForSessionListVXStyle = TimeUtils.getNewCreateTimeDescriptionForSessionListVXStyle(context, jLongValue * 1000);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(newCreateTimeDescriptionForSessionListVXStyle);
            sb.append(" · ");
            sb.append(C817760Vvn.LJFF(R.string.__res_0x7f11401f));
            objectRef.element = StringBuilderCache.release(sb);
            C0FF8 c0ff8 = new C0FF8();
            Long creatorUid = fileContent.getCreatorUid();
            if (creatorUid != null) {
                string = creatorUid.toString();
            }
            c0ff8.LIZ.LIZ = string;
            c0ff8.LIZ.LJ = "setFileCreatorContent";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS486S0200000_13(chatFileViewHolder, (ChatFileViewHolder) objectRef, (Ref.ObjectRef<String>) 92));
        }
    }
}
