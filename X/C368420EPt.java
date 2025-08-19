package X;

import com.bytedance.kmp.shopping.live.model.AuctionAtmosphere;
import com.bytedance.kmp.shopping.live.model.AuctionInfo;
import com.bytedance.kmp.shopping.live.model.ECHotAtmosphere;
import com.bytedance.kmp.shopping.live.model.KMPProductRefreshMessage;
import com.bytedance.kmp.shopping.live.model.ProductInfo;
import com.bytedance.kmp.shopping.live.model.RequestInfo;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0EPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C368420EPt implements GeneratedSerializer<KMPProductRefreshMessage> {
    public static final C368420EPt LIZ;
    public static final PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    static {
        C368420EPt c368420EPt = new C368420EPt();
        LIZ = c368420EPt;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.shopping.live.model.KMPProductRefreshMessage", c368420EPt, 10);
        pluginGeneratedSerialDescriptor.addElement("promotion_id", true);
        pluginGeneratedSerialDescriptor.addElement("channel_type", true);
        pluginGeneratedSerialDescriptor.addElement("channel_id", true);
        pluginGeneratedSerialDescriptor.addElement("action_type", true);
        pluginGeneratedSerialDescriptor.addElement("request_info", true);
        pluginGeneratedSerialDescriptor.addElement("product_info", true);
        pluginGeneratedSerialDescriptor.addElement("hot_atmosphere", true);
        pluginGeneratedSerialDescriptor.addElement("auction_info", true);
        pluginGeneratedSerialDescriptor.addElement("auction_atmosphere", true);
        pluginGeneratedSerialDescriptor.addElement("update_ts", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        return new KSerializer[]{longSerializer, longSerializer, longSerializer, IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(C367920ENv.LIZ), BuiltinSerializersKt.getNullable(C0EII.LIZ), BuiltinSerializersKt.getNullable(C368500EQb.LIZ), BuiltinSerializersKt.getNullable(C368410EPs.LIZ), BuiltinSerializersKt.getNullable(C0EQY.LIZ), longSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        long jDecodeLongElement;
        int iDecodeIntElement;
        ProductInfo productInfo;
        AuctionInfo auctionInfo;
        AuctionAtmosphere auctionAtmosphere;
        long jDecodeLongElement2;
        long jDecodeLongElement3;
        long jDecodeLongElement4;
        RequestInfo requestInfo;
        int i;
        ECHotAtmosphere eCHotAtmosphere;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 8;
        ECHotAtmosphere eCHotAtmosphere2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 0);
            jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 1);
            jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 2);
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 3);
            requestInfo = (RequestInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C367920ENv.LIZ, null);
            productInfo = (ProductInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C0EII.LIZ, null);
            eCHotAtmosphere = (ECHotAtmosphere) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, C368500EQb.LIZ, null);
            auctionInfo = (AuctionInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, C368410EPs.LIZ, null);
            auctionAtmosphere = (AuctionAtmosphere) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, C0EQY.LIZ, null);
            jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 9);
            i = 1023;
        } else {
            jDecodeLongElement = 0;
            iDecodeIntElement = 0;
            productInfo = null;
            auctionInfo = null;
            auctionAtmosphere = null;
            jDecodeLongElement2 = 0;
            jDecodeLongElement3 = 0;
            jDecodeLongElement4 = 0;
            requestInfo = null;
            i = 0;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        eCHotAtmosphere = eCHotAtmosphere2;
                        break;
                    case 0:
                        jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 0);
                        i |= 1;
                        break;
                    case 1:
                        jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 1);
                        i |= 2;
                        break;
                    case 2:
                        jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 2);
                        i |= 4;
                        break;
                    case 3:
                        iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 3);
                        i |= 8;
                        break;
                    case 4:
                        requestInfo = (RequestInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C367920ENv.LIZ, requestInfo);
                        i |= 16;
                        break;
                    case 5:
                        productInfo = (ProductInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C0EII.LIZ, productInfo);
                        i |= 32;
                        break;
                    case 6:
                        eCHotAtmosphere2 = (ECHotAtmosphere) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, C368500EQb.LIZ, eCHotAtmosphere2);
                        i |= 64;
                        break;
                    case 7:
                        auctionInfo = (AuctionInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, C368410EPs.LIZ, auctionInfo);
                        i |= 128;
                        break;
                    case 8:
                        auctionAtmosphere = (AuctionAtmosphere) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i2, C0EQY.LIZ, auctionAtmosphere);
                        i |= 256;
                        break;
                    case 9:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 9);
                        i |= 512;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 8;
            } while (1 != 0);
            eCHotAtmosphere = eCHotAtmosphere2;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new KMPProductRefreshMessage(i, jDecodeLongElement3, jDecodeLongElement, jDecodeLongElement4, iDecodeIntElement, requestInfo, productInfo, eCHotAtmosphere, auctionInfo, auctionAtmosphere, jDecodeLongElement2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        KMPProductRefreshMessage value = (KMPProductRefreshMessage) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 0, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || value.LIZIZ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 1, value.LIZIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || value.LIZJ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 2, value.LIZJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LIZLLL != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 3, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C367920ENv.LIZ, value.LJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C0EII.LIZ, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || value.LJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, C368500EQb.LIZ, value.LJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || value.LJII != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, C368410EPs.LIZ, value.LJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || value.LJIIIIZZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, C0EQY.LIZ, value.LJIIIIZZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || value.LJIIIZ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 9, value.LJIIIZ);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
