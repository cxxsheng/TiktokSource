package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C266110AOg;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class PageInfoFlexImpl extends FlexModelBase<PageInfo> implements PageInfo, C07WH {
    public final IImageModel backgroundImg;
    public NullableCachedModelProperty<IImageModel> backgroundImgDelegate;
    public final String buttonText;
    public final Map<String, String> extra;
    public final IImageModel iconImage;
    public NullableCachedModelProperty<IImageModel> iconImageDelegate;
    public final PageInfoBar pageProgressBar;
    public NullableCachedModelProperty<PageInfoBar> pageProgressBarDelegate;
    public final String schemeUrl;
    public final String text;
    public final String title;
    public final IImageModel titleImg;
    public NullableCachedModelProperty<IImageModel> titleImgDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public IImageModel getBackgroundImg() {
        return this.backgroundImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public IImageModel getIconImage() {
        return this.iconImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public PageInfoBar getPageProgressBar() {
        return this.pageProgressBarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public IImageModel getTitleImg() {
        return this.titleImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public String getButtonText() {
        FlexDataNode dataNode = getDataNode();
        PageInfo.Companion.getClass();
        return (String) dataNode.get(C266110AOg.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        PageInfo.Companion.getClass();
        return (Map) dataNode.get(C266110AOg.LJIIIIZZ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public String getSchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        PageInfo.Companion.getClass();
        return (String) dataNode.get(C266110AOg.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        PageInfo.Companion.getClass();
        return (String) dataNode.get(C266110AOg.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfo
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        PageInfo.Companion.getClass();
        return (String) dataNode.get(C266110AOg.LIZIZ, null);
    }

    public PageInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PageInfo.class));
        PageInfo.Companion.getClass();
        this.titleImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266110AOg.LJFF, null);
        this.backgroundImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266110AOg.LJI, null);
        this.iconImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C266110AOg.LJII, null);
        this.pageProgressBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C266110AOg.LJIIIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        PageInfo.Companion.getClass();
        this.titleImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266110AOg.LJFF, null);
        this.backgroundImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C266110AOg.LJI, null);
        this.iconImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C266110AOg.LJII, null);
        this.pageProgressBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C266110AOg.LJIIIZ, null);
        getDataNode().initWith(reader, C266110AOg.LJIIJ);
    }
}
