package com.bytedance.android.live.api;

import X.C21248617yr;
import X.InterfaceC21248217yn;
import android.os.Parcel;
import android.text.TextUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface IImageModel extends FlexModel<IImageModel>, IImageModelBase {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean equalsOnlyUri(Object obj);

    String getAvgColor();

    int getHeight();

    String getIconStub();

    IContent getImageContent();

    int getImageType();

    @SerializedName("open_web_url")
    String getSchema();

    @Override // com.bytedance.android.live.api.IImageModelBase
    String getUri();

    @Override // com.bytedance.android.live.api.IImageModelBase
    List<String> getUrls();

    int getWidth();

    boolean isAnimated();

    boolean isFeedCandidate();

    boolean isLoaded();

    boolean isMonitored();

    boolean isResizableImg();

    boolean isValid();

    /* synthetic */ void setAnimated(boolean z);

    void setAvgColor(String str);

    void setContent(IContent iContent);

    void setHeight(int i);

    void setIconStub(String str);

    void setImageType(int i);

    void setIsResizableImg(boolean z);

    void setLoaded(boolean z);

    void setSchema(String str);

    @Override // com.bytedance.android.live.api.IImageModelBase
    void setUri(String str);

    @Override // com.bytedance.android.live.api.IImageModelBase
    void setUrls(List<String> list);

    void setWidth(int i);

    String toString();

    /* renamed from: com.bytedance.android.live.api.IImageModel$-CC, reason: invalid class name */
    /* loaded from: classes51.dex */
    public final /* synthetic */ class CC {
        public static IImageModel instantiate() {
            return (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        }

        public static IImageModel genBy(String str) {
            IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            iImageModel.setUrls(Collections.singletonList(str));
            return iImageModel;
        }

        public static IImageModel genBy(String str, List<String> list) {
            IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            iImageModel.setUri(str);
            iImageModel.setUrls(list);
            return iImageModel;
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public interface IContent extends FlexModel<IContent> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        int describeContents();

        String getAccessibilityText();

        String getFontColor();

        long getLevel();

        String getName();

        void setAccessibilityText(String str);

        void setFontColor(String str);

        void setLevel(long j);

        void setName(String str);

        void writeToParcel(Parcel parcel, int i);

        /* renamed from: com.bytedance.android.live.api.IImageModel$IContent$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static boolean isValid(IContent iContent) {
                if (iContent != null && !TextUtils.isEmpty(iContent.getName()) && !TextUtils.isEmpty(iContent.getFontColor())) {
                    return true;
                }
                return false;
            }
        }
    }
}
